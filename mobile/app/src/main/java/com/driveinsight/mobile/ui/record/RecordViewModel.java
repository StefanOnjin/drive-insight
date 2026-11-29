package com.driveinsight.mobile.ui.record;

import android.app.Application;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.driveinsight.mobile.data.dto.request.CreateDriveRequest;
import com.driveinsight.mobile.data.dto.request.FinishDriveRequest;
import com.driveinsight.mobile.data.dto.response.CreateDriveResponse;
import com.driveinsight.mobile.data.dto.response.FinishDriveResponse;
import com.driveinsight.mobile.data.repository.DriveRepository;
import com.driveinsight.mobile.recording.DriveRecordingService;

import java.time.Instant;

public class RecordViewModel extends AndroidViewModel {

    public enum State {
        READY,
        STARTING,
        RECORDING,
        FINISHING
    }

    private final DriveRepository repository = new DriveRepository();
    private final MutableLiveData<State> state = new MutableLiveData<>(State.READY);
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();
    private String driveId;

    public RecordViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<State> getState() {
        return state;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void startDrive() {
        if (state.getValue() != State.READY) {
            return;
        }

        state.setValue(State.STARTING);
        errorMessage.setValue(null);

        repository.createDrive(
                new CreateDriveRequest(Instant.now().toString()),
                new DriveRepository.CreateDriveCallback() {
                    @Override
                    public void onSuccess(CreateDriveResponse response) {
                        driveId = response.getDriveId();
                        startRecordingService();
                        state.setValue(State.RECORDING);
                    }

                    @Override
                    public void onError(String message) {
                        errorMessage.setValue(message);
                        state.setValue(State.READY);
                    }
                }
        );
    }

    public void finishDrive() {
        if (state.getValue() != State.RECORDING || driveId == null) {
            return;
        }

        state.setValue(State.FINISHING);
        errorMessage.setValue(null);

        repository.finishDrive(
                driveId,
                new FinishDriveRequest(Instant.now().toString()),
                new DriveRepository.FinishDriveCallback() {
                    @Override
                    public void onSuccess(FinishDriveResponse response) {
                        stopRecordingService();
                        driveId = null;
                        state.setValue(State.READY);
                    }

                    @Override
                    public void onError(String message) {
                        errorMessage.setValue(message);
                        state.setValue(State.RECORDING);
                    }
                }
        );
    }

    private void startRecordingService() {
        Intent intent = new Intent(getApplication(), DriveRecordingService.class);
        intent.setAction(DriveRecordingService.ACTION_START);
        intent.putExtra(DriveRecordingService.EXTRA_DRIVE_ID, driveId);
        ContextCompat.startForegroundService(getApplication(), intent);
    }

    private void stopRecordingService() {
        Intent intent = new Intent(getApplication(), DriveRecordingService.class);
        intent.setAction(DriveRecordingService.ACTION_STOP);
        getApplication().startService(intent);
    }
}
