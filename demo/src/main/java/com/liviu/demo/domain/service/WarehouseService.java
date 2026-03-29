package com.liviu.demo.domain.service;

import com.liviu.demo.domain.model.SensorReading;
import com.liviu.demo.domain.model.SensorType;
import org.slf4j.LoggerFactory;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;

@Component
public class WarehouseService {

    private static final Logger log = LoggerFactory.getLogger(WarehouseService.class);

    private final SensorParser parser;

    public WarehouseService(SensorParser parser) {
        this.parser = parser;
    }

    @ServiceActivator(inputChannel = "temperatureInputChannel", outputChannel = "monitoringChannel")
    public SensorReading handleTemperature(byte[] payload) {
        SensorReading reading = parser.parse(payload, SensorType.TEMPERATURE);
        log.info("[Warehouse] Temperature reading received → {}", reading);
        return reading;
    }

    @ServiceActivator(inputChannel = "humidityInputChannel", outputChannel = "monitoringChannel")
    public SensorReading handleHumidity(byte[] payload) {
        SensorReading reading = parser.parse(payload, SensorType.HUMIDITY);
        log.info("[Warehouse] Humidity reading received    → {}", reading);
        return reading;
    }
}
