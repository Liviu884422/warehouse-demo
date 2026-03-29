package com.liviu.demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "monitoring")
public class ThresholdProperties {
    private double temperatureThreshold;
    private double humidityThreshold;

    public double getTemperatureThreshold() {
        return temperatureThreshold;
    }

    public void setTemperatureThreshold(double temperatureThreshold) {
        this.temperatureThreshold = temperatureThreshold;
    }

    public double getHumidityThreshold() {
        return humidityThreshold;
    }

    public void setHumidityThreshold(double humidityThreshold) {
        this.humidityThreshold = humidityThreshold;
    }

}
