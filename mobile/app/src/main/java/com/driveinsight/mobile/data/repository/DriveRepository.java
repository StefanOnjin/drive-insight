package com.driveinsight.mobile.data.repository;

import com.driveinsight.mobile.data.api.DriveApiService;
import com.driveinsight.mobile.data.api.RetrofitClient;
import com.driveinsight.mobile.data.dto.response.DriveDetailResponse;
import com.driveinsight.mobile.data.dto.response.DriveListItemResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DriveRepository {

    private final DriveApiService apiService;

    public DriveRepository() {
        apiService = RetrofitClient.getInstance().create(DriveApiService.class);
    }

    public void getDrives(DriveListCallback callback) {
        apiService.getDrives().enqueue(new Callback<List<DriveListItemResponse>>() {
            @Override
            public void onResponse(
                    Call<List<DriveListItemResponse>> call,
                    Response<List<DriveListItemResponse>> response
            ) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                    return;
                }

                callback.onError("Request failed with status " + response.code());
            }

            @Override
            public void onFailure(Call<List<DriveListItemResponse>> call, Throwable throwable) {
                String message = throwable.getMessage();
                callback.onError(message == null ? "Unable to load drives" : message);
            }
        });
    }

    public void getDrive(String driveId, DriveDetailCallback callback) {
        apiService.getDrive(driveId).enqueue(new Callback<DriveDetailResponse>() {
            @Override
            public void onResponse(
                    Call<DriveDetailResponse> call,
                    Response<DriveDetailResponse> response
            ) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                    return;
                }

                callback.onError("Request failed with status " + response.code());
            }

            @Override
            public void onFailure(Call<DriveDetailResponse> call, Throwable throwable) {
                String message = throwable.getMessage();
                callback.onError(message == null ? "Unable to load drive details" : message);
            }
        });
    }

    public interface DriveListCallback {
        void onSuccess(List<DriveListItemResponse> drives);

        void onError(String message);
    }

    public interface DriveDetailCallback {
        void onSuccess(DriveDetailResponse drive);

        void onError(String message);
    }
}
