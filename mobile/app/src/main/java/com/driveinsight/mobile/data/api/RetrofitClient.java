package com.driveinsight.mobile.data.api;

import com.driveinsight.mobile.BuildConfig;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public final class RetrofitClient {

    private static final Retrofit INSTANCE = new Retrofit.Builder()
            .baseUrl(BuildConfig.API_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build();

    private RetrofitClient() {
    }

    public static Retrofit getInstance() {
        return INSTANCE;
    }
}
