package com.driveinsight.mobile.data.repository;

import com.driveinsight.mobile.data.api.DriveApiService;
import com.driveinsight.mobile.data.api.RetrofitClient;
import com.driveinsight.mobile.data.dto.request.AddReadingsRequest;
import com.driveinsight.mobile.data.dto.request.CreateDriveRequest;
import com.driveinsight.mobile.data.dto.request.FinishDriveRequest;
import com.driveinsight.mobile.data.dto.response.AddReadingsResponse;
import com.driveinsight.mobile.data.dto.response.CreateDriveResponse;
import com.driveinsight.mobile.data.dto.response.DriveDetailResponse;
import com.driveinsight.mobile.data.dto.response.DriveListItemResponse;
import com.driveinsight.mobile.data.dto.response.FinishDriveResponse;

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

    public void createDrive(CreateDriveRequest request, CreateDriveCallback callback) {
        apiService.createDrive(request).enqueue(new Callback<CreateDriveResponse>() {
            @Override
            public void onResponse(
                    Call<CreateDriveResponse> call,
                    Response<CreateDriveResponse> response
            ) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                    return;
                }

                callback.onError("Request failed with status " + response.code());
            }

            @Override
            public void onFailure(Call<CreateDriveResponse> call, Throwable throwable) {
                String message = throwable.getMessage();
                callback.onError(message == null ? "Unable to create drive" : message);
            }
        });
    }

    public void addReadings(
            String driveId,
            AddReadingsRequest request,
            AddReadingsCallback callback
    ) {
        apiService.addReadings(driveId, request).enqueue(new Callback<AddReadingsResponse>() {
            @Override
            public void onResponse(
                    Call<AddReadingsResponse> call,
                    Response<AddReadingsResponse> response
            ) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                    return;
                }

                callback.onError("Request failed with status " + response.code());
            }

            @Override
            public void onFailure(Call<AddReadingsResponse> call, Throwable throwable) {
                String message = throwable.getMessage();
                callback.onError(message == null ? "Unable to send readings" : message);
            }
        });
    }

    public void finishDrive(
            String driveId,
            FinishDriveRequest request,
            FinishDriveCallback callback
    ) {
        apiService.finishDrive(driveId, request).enqueue(new Callback<FinishDriveResponse>() {
            @Override
            public void onResponse(
                    Call<FinishDriveResponse> call,
                    Response<FinishDriveResponse> response
            ) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                    return;
                }

                callback.onError("Request failed with status " + response.code());
            }

            @Override
            public void onFailure(Call<FinishDriveResponse> call, Throwable throwable) {
                String message = throwable.getMessage();
                callback.onError(message == null ? "Unable to finish drive" : message);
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

    public interface CreateDriveCallback {
        void onSuccess(CreateDriveResponse response);

        void onError(String message);
    }

    public interface AddReadingsCallback {
        void onSuccess(AddReadingsResponse response);

        void onError(String message);
    }

    public interface FinishDriveCallback {
        void onSuccess(FinishDriveResponse response);

        void onError(String message);
    }
}
