package com.driveinsight.mobile.ui.history;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.driveinsight.mobile.data.dto.response.DriveDetailResponse;
import com.driveinsight.mobile.data.repository.DriveRepository;

public class DriveDetailViewModel extends ViewModel {

    private final DriveRepository repository = new DriveRepository();
    private final MutableLiveData<DriveDetailResponse> drive = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public LiveData<DriveDetailResponse> getDrive() {
        return drive;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadDrive(String driveId) {
        isLoading.setValue(true);
        errorMessage.setValue(null);

        repository.getDrive(driveId, new DriveRepository.DriveDetailCallback() {
            @Override
            public void onSuccess(DriveDetailResponse result) {
                drive.setValue(result);
                isLoading.setValue(false);
            }

            @Override
            public void onError(String message) {
                errorMessage.setValue(message);
                isLoading.setValue(false);
            }
        });
    }
}
