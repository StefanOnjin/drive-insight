package com.driveinsight.mobile.data.dto.response;

import java.util.List;

public class DriveDetailResponse {

    private String driveId;
    private String startedAt;
    private String endedAt;
    private String status;
    private Analysis analysis;
    private List<DetectedEvent> events;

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

    public Analysis getAnalysis() {
        return analysis;
    }

    public List<DetectedEvent> getEvents() {
        return events;
    }

    public static class Analysis {
        private int durationSeconds;
        private double distanceMeters;
        private double averageSpeedKmh;
        private double maxSpeedKmh;
        private int harshAccelerationCount;
        private int harshBrakingCount;
        private int sharpTurnCount;
        private int score;
        private String summary;

        public int getDurationSeconds() {
            return durationSeconds;
        }

        public double getDistanceMeters() {
            return distanceMeters;
        }

        public double getAverageSpeedKmh() {
            return averageSpeedKmh;
        }

        public double getMaxSpeedKmh() {
            return maxSpeedKmh;
        }

        public int getHarshAccelerationCount() {
            return harshAccelerationCount;
        }

        public int getHarshBrakingCount() {
            return harshBrakingCount;
        }

        public int getSharpTurnCount() {
            return sharpTurnCount;
        }

        public int getScore() {
            return score;
        }

        public String getSummary() {
            return summary;
        }
    }

    public static class DetectedEvent {
        private String type;
        private String timestamp;
        private double latitude;
        private double longitude;
        private String severity;
        private double value;

        public String getType() {
            return type;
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

        public String getSeverity() {
            return severity;
        }

        public double getValue() {
            return value;
        }
    }
}
