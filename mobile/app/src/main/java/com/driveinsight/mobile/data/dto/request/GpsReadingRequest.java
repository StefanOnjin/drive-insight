package com.driveinsight.mobile.data.dto.request;

public class GpsReadingRequest {

    private final String timestamp;
    private final double latitude;
    private final double longitude;
    private final Double speedMps;
    private final Double accuracyMeters;

    public GpsReadingRequest(
            String timestamp,
            double latitude,
            double longitude,
            Double speedMps,
            Double accuracyMeters
    ) {
        this.timestamp = timestamp;
        this.latitude = latitude;
        this.longitude = longitude;
        this.speedMps = speedMps;
        this.accuracyMeters = accuracyMeters;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public Double getSpeedMps() {
        return speedMps;
    }

    public Double getAccuracyMeters() {
        return accuracyMeters;
    }
}
