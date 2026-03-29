package com.liviu.demo.domain.service;

import com.liviu.demo.domain.model.SensorReading;
import com.liviu.demo.domain.model.SensorType;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Component
public class SensorParser {

    public SensorReading parse(byte[] payload, SensorType type) {
        String raw = new String(payload, StandardCharsets.UTF_8).trim();

        Map<String, String> fields = extractFields(raw);

        String sensorId = requireField(fields, "sensor_id", raw);
        double value = parseValue(requireField(fields, "value", raw), raw);

        return new SensorReading(sensorId, type, value, Instant.now());
    }

    private Map<String, String> extractFields(String raw) {
        Map<String, String> fields = new HashMap<>();
        for (String segment : raw.split(";")) {
            String[] kv = segment.trim().split("=", 2);
            if (kv.length == 2) {
                fields.put(kv[0].trim(), kv[1].trim());
            }
        }
        return fields;
    }

    private String requireField(Map<String, String> fields, String key, String raw) {
        String value = fields.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Missing required field '%s' in payload: [%s]".formatted(key, raw));
        }
        return value;
    }

    private double parseValue(String raw, String original) {
        try {
            return Double.parseDouble(raw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Cannot parse numeric value '%s' in payload: [%s]".formatted(raw, original), e);
        }
    }
}
