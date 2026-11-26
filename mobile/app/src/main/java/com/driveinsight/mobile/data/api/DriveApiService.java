package com.driveinsight.mobile.data.api;

import com.driveinsight.mobile.data.dto.response.DriveListItemResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface DriveApiService {

    @GET("api/v1/drives")
    Call<List<DriveListItemResponse>> getDrives();
}
