package com.example.weather_monitor.dto;

import java.time.Instant;

public record PingResponse(String application, String status, Instant time) {
}