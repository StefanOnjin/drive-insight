package com.driveinsight.mobile.data.api;

import com.driveinsight.mobile.data.dto.response.DriveDetailResponse;
import com.driveinsight.mobile.data.dto.response.DriveListItemResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface DriveApiService {

    @GET("api/v1/drives")
    Call<List<DriveListItemResponse>> getDrives();

    @GET("api/v1/drives/{id}")
    Call<DriveDetailResponse> getDrive(@Path("id") String driveId);
}
