package com.driveinsight.mobile.data.dto.request;

public class FinishDriveRequest {

    private final String endedAt;

    public FinishDriveRequest(String endedAt) {
        this.endedAt = endedAt;
    }

    public String getEndedAt() {
        return endedAt;
    }
}
