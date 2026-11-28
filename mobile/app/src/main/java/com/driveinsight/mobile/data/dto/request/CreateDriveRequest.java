package com.driveinsight.mobile.data.dto.request;

public class CreateDriveRequest {

    private final String startedAt;

    public CreateDriveRequest(String startedAt) {
        this.startedAt = startedAt;
    }

    public String getStartedAt() {
        return startedAt;
    }
}
