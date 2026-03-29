package com.liviu.demo.config;

import java.util.concurrent.Executors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.channel.ExecutorChannel;
import org.springframework.integration.config.EnableIntegration;
import org.springframework.integration.ip.udp.UnicastReceivingChannelAdapter;
import org.springframework.messaging.MessageChannel;

@Configuration
@EnableIntegration
public class IntegrationConfig {

    @Value("${sensor.temperature.port:3344}")
    private int temperaturePort;

    @Value("${sensor.humidity.port:3355}")
    private int humidityPort;

    @Bean
    public MessageChannel temperatureInputChannel() {
        return new DirectChannel();
    }

    @Bean
    public MessageChannel humidityInputChannel() {
        return new DirectChannel();
    }

    @Bean
    public MessageChannel monitoringChannel() {
        return new ExecutorChannel(Executors.newCachedThreadPool());
    }

    @Bean
    public UnicastReceivingChannelAdapter temperatureUdpAdapter() {
        UnicastReceivingChannelAdapter adapter = new UnicastReceivingChannelAdapter(temperaturePort);
        adapter.setOutputChannel(temperatureInputChannel());
        return adapter;
    }

    @Bean
    public UnicastReceivingChannelAdapter humidityUdpAdapter() {
        UnicastReceivingChannelAdapter adapter = new UnicastReceivingChannelAdapter(humidityPort);
        adapter.setOutputChannel(humidityInputChannel());
        return adapter;
    }
}
