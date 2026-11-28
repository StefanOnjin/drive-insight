package com.driveinsight.mobile.data.api;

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
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.POST;

public interface DriveApiService {

    @GET("api/v1/drives")
    Call<List<DriveListItemResponse>> getDrives();

    @GET("api/v1/drives/{id}")
    Call<DriveDetailResponse> getDrive(@Path("id") String driveId);

    @POST("api/v1/drives")
    Call<CreateDriveResponse> createDrive(@Body CreateDriveRequest request);

    @POST("api/v1/drives/{id}/readings")
    Call<AddReadingsResponse> addReadings(
            @Path("id") String driveId,
            @Body AddReadingsRequest request
    );

    @POST("api/v1/drives/{id}/finish")
    Call<FinishDriveResponse> finishDrive(
            @Path("id") String driveId,
            @Body FinishDriveRequest request
    );
}
