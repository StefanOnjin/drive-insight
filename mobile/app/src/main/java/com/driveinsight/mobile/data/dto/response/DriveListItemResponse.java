package com.driveinsight.mobile.data.dto.response;

public class DriveListItemResponse {

    private String driveId;
    private String startedAt;
    private String endedAt;
    private String status;
    private Integer durationSeconds;
    private Double distanceMeters;
    private Double averageSpeedKmh;
    private Double maxSpeedKmh;
    private Integer score;
    private int eventCount;

    public String getDriveId() {
        return driveId;
    }

    public String getStartedAt() {
        return startedAt;
    }

    public String getEndedAt() {
        return endedAt;
    }

    public String getStatus() {
        return status;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public Double getDistanceMeters() {
        return distanceMeters;
    }

    public Double getAverageSpeedKmh() {
        return averageSpeedKmh;
    }

    public Double getMaxSpeedKmh() {
        return maxSpeedKmh;
    }

    public Integer getScore() {
        return score;
    }

    public int getEventCount() {
        return eventCount;
    }
}
