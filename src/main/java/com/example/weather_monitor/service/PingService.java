package com.example.weather_monitor.service;

import com.example.weather_monitor.dto.PingResponse;
import java.time.Instant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PingService {

    private final String applicationName;

    public PingService(@Value("${spring.application.name}") String applicationName) {
        this.applicationName = applicationName;
    }

    public PingResponse ping() {
        return new PingResponse(applicationName, "UP", Instant.now());
    }
}
