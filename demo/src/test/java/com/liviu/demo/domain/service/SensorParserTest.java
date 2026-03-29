package com.liviu.demo.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.nio.charset.StandardCharsets;

import com.liviu.demo.domain.model.SensorReading;
import com.liviu.demo.domain.model.SensorType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SensorParserTest {

    private SensorParser parser;

    @BeforeEach
    void setUp() {
        parser = new SensorParser();
    }

    @Test
    void parsesTemperatureReading() {
        byte[] payload = "sensor_id=t1; value=30".getBytes(StandardCharsets.UTF_8);

        SensorReading reading = parser.parse(payload, SensorType.TEMPERATURE);

        assertThat(reading.sensorId()).isEqualTo("t1");
        assertThat(reading.type()).isEqualTo(SensorType.TEMPERATURE);
        assertThat(reading.value()).isEqualTo(30.0);
        assertThat(reading.timestamp()).isNotNull();
    }

    @Test
    void parsesHumidityReading() {
        byte[] payload = "sensor_id=h1; value=40".getBytes(StandardCharsets.UTF_8);

        SensorReading reading = parser.parse(payload, SensorType.HUMIDITY);

        assertThat(reading.sensorId()).isEqualTo("h1");
        assertThat(reading.type()).isEqualTo(SensorType.HUMIDITY);
        assertThat(reading.value()).isEqualTo(40.0);
    }

    @Test
    void parsesReadingWithDecimalValue() {
        byte[] payload = "sensor_id=t2; value=34.7".getBytes(StandardCharsets.UTF_8);

        SensorReading reading = parser.parse(payload, SensorType.TEMPERATURE);

        assertThat(reading.value()).isEqualTo(34.7);
    }

    @Test
    void toleratesExtraWhitespace() {
        byte[] payload = "  sensor_id = t3 ;  value = 28  ".getBytes(StandardCharsets.UTF_8);

        SensorReading reading = parser.parse(payload, SensorType.TEMPERATURE);

        assertThat(reading.sensorId()).isEqualTo("t3");
        assertThat(reading.value()).isEqualTo(28.0);
    }

    @Test
    void throwsWhenSensorIdMissing() {
        byte[] payload = "value=30".getBytes(StandardCharsets.UTF_8);

        assertThatThrownBy(() -> parser.parse(payload, SensorType.TEMPERATURE))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("sensor_id");
    }

    @Test
    void throwsWhenValueMissing() {
        byte[] payload = "sensor_id=t1".getBytes(StandardCharsets.UTF_8);

        assertThatThrownBy(() -> parser.parse(payload, SensorType.TEMPERATURE))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("value");
    }

    @Test
    void throwsWhenValueIsNotNumeric() {
        byte[] payload = "sensor_id=t1; value=hot".getBytes(StandardCharsets.UTF_8);

        assertThatThrownBy(() -> parser.parse(payload, SensorType.TEMPERATURE))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Cannot parse numeric value");
    }
}
