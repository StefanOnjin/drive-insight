package com.driveinsight.mobile.data.dto.request;

public class MotionReadingRequest {

    private final String timestamp;
    private final Vector3 accelerometer;
    private final Vector3 gyroscope;

    public MotionReadingRequest(String timestamp, Vector3 accelerometer, Vector3 gyroscope) {
        this.timestamp = timestamp;
        this.accelerometer = accelerometer;
        this.gyroscope = gyroscope;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public Vector3 getAccelerometer() {
        return accelerometer;
    }

    public Vector3 getGyroscope() {
        return gyroscope;
    }

    public static class Vector3 {
        private final double x;
        private final double y;
        private final double z;

        public Vector3(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }

        public double getZ() {
            return z;
        }
    }
}
