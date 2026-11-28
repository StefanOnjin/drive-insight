package com.driveinsight.mobile.data.dto.request;

import java.util.List;

public class AddReadingsRequest {

    private final List<GpsReadingRequest> gpsReadings;
    private final List<MotionReadingRequest> motionReadings;

    public AddReadingsRequest(
            List<GpsReadingRequest> gpsReadings,
            List<MotionReadingRequest> motionReadings
    ) {
        this.gpsReadings = gpsReadings;
        this.motionReadings = motionReadings;
    }

    public List<GpsReadingRequest> getGpsReadings() {
        return gpsReadings;
    }

    public List<MotionReadingRequest> getMotionReadings() {
        return motionReadings;
    }
}
