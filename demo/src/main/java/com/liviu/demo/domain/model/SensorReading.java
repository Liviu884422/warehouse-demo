package com.liviu.demo.domain.model;

import java.time.Instant;

public record SensorReading(
        String sensorId,
        SensorType type,
        double value,
        Instant timestamp
) {
    @Override
    public String toString() {
        String unit = type == SensorType.TEMPERATURE ? "°C" : "%";
        return "SensorReading[sensorId=%s, type=%s, value=%s%s, timestamp=%s]"
                .formatted(sensorId, type, value, unit, timestamp);
    }
}