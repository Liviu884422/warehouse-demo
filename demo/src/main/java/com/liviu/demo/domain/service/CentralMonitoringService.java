package com.liviu.demo.domain.service;

import com.liviu.demo.config.ThresholdProperties;
import com.liviu.demo.domain.model.SensorReading;
import com.liviu.demo.domain.model.SensorType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.stereotype.Component;


@Component
public class CentralMonitoringService {

    private static final Logger log = LoggerFactory.getLogger(CentralMonitoringService.class);

    private final ThresholdProperties thresholds;

    public CentralMonitoringService(ThresholdProperties thresholds) {
        this.thresholds = thresholds;
    }

    @ServiceActivator(inputChannel = "monitoringChannel")
    public void process(SensorReading reading) {
        log.debug("[Central] Evaluating {}", reading);

        if (shouldTriggerAlarm(reading)) {
            double threshold = thresholdFor(reading.type());
            String unit = unitFor(reading.type());

            log.warn(
                    "Alarm triggered for sensor [{}] | type: {} | value: {}{} exceeds threshold of {}{}",
                    reading.sensorId(),
                    reading.type(),
                    reading.value(), unit,
                    threshold, unit
            );
        } else {
            log.info(
                    "Reading OK: sensor [{}] | type: {} | value: {}{}",
                    reading.sensorId(),
                    reading.type(),
                    reading.value(),
                    unitFor(reading.type())
            );
        }
    }

    public boolean shouldTriggerAlarm(SensorReading reading) {
        return reading.value() > thresholdFor(reading.type());
    }

    private double thresholdFor(SensorType type) {
        return switch (type) {
            case TEMPERATURE -> thresholds.getTemperatureThreshold();
            case HUMIDITY    -> thresholds.getHumidityThreshold();
        };
    }

    private String unitFor(SensorType type) {
        return switch (type) {
            case TEMPERATURE -> "°C";
            case HUMIDITY    -> "%";
        };
    }

}
