package com.driveinsight.mobile.ui.record;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.driveinsight.mobile.data.dto.request.CreateDriveRequest;
import com.driveinsight.mobile.data.dto.request.FinishDriveRequest;
import com.driveinsight.mobile.data.dto.response.CreateDriveResponse;
import com.driveinsight.mobile.data.dto.response.FinishDriveResponse;
import com.driveinsight.mobile.data.repository.DriveRepository;

import java.time.Instant;

public class RecordViewModel extends ViewModel {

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
}
