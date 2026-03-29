package com.liviu.demo.domain.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import com.liviu.demo.domain.model.SensorReading;
import com.liviu.demo.domain.model.SensorType;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.NONE,
        properties = {
                "sensor.temperature.port=23344",
                "sensor.humidity.port=23355"
        }
)
class CentralMonitoringServiceTest {

    @Autowired
    private CentralMonitoringService service;

    @Test
    void noAlarmWhenTemperatureBelowThreshold() {
        assertThat(service.shouldTriggerAlarm(reading("t1", SensorType.TEMPERATURE, 30.0))).isFalse();
    }

    @Test
    void noAlarmWhenTemperatureExactlyAtThreshold() {
        assertThat(service.shouldTriggerAlarm(reading("t1", SensorType.TEMPERATURE, 35.0))).isFalse();
    }

    @Test
    void alarmWhenTemperatureExceedsThreshold() {
        assertThat(service.shouldTriggerAlarm(reading("t1", SensorType.TEMPERATURE, 35.1))).isTrue();
    }

    @Test
    void noAlarmWhenHumidityBelowThreshold() {
        assertThat(service.shouldTriggerAlarm(reading("h1", SensorType.HUMIDITY, 40.0))).isFalse();
    }

    @Test
    void noAlarmWhenHumidityExactlyAtThreshold() {
        assertThat(service.shouldTriggerAlarm(reading("h1", SensorType.HUMIDITY, 50.0))).isFalse();
    }

    @Test
    void alarmWhenHumidityExceedsThreshold() {
        assertThat(service.shouldTriggerAlarm(reading("h1", SensorType.HUMIDITY, 50.1))).isTrue();
    }

    private SensorReading reading(String id, SensorType type, double value) {
        return new SensorReading(id, type, value, Instant.now());
    }

}
