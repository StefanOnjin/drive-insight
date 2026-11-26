package com.driveinsight.mobile.ui.history;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.driveinsight.mobile.data.dto.response.DriveListItemResponse;
import com.driveinsight.mobile.data.repository.DriveRepository;

import java.util.Collections;
import java.util.List;

public class HistoryViewModel extends ViewModel {

    private final DriveRepository repository;
    private final MutableLiveData<List<DriveListItemResponse>> drives =
            new MutableLiveData<>(Collections.emptyList());
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public HistoryViewModel() {
        repository = new DriveRepository();
        loadDrives();
    }

    public LiveData<List<DriveListItemResponse>> getDrives() {
        return drives;
    }

    public LiveData<Boolean> getIsLoading() {
        return isLoading;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadDrives() {
        isLoading.setValue(true);
        errorMessage.setValue(null);

        repository.getDrives(new DriveRepository.DriveListCallback() {
            @Override
            public void onSuccess(List<DriveListItemResponse> result) {
                drives.setValue(result);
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
