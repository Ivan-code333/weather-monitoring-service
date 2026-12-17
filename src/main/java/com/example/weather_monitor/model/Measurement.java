package com.example.weather_monitor.model;

import java.time.OffsetDateTime;

public record Measurement(long measurementId, long cityId,
                          OffsetDateTime measuredAt, double temperature,
                          int humidity, double windSpeed, double precipitation) {
}
