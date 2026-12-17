package com.example.weather_monitor.client;

import com.fasterxml.jackson.annotation.JsonProperty;

public record OpenMeteoResponse(Current current) {
    public record Current(
            String time,
            @JsonProperty("temperature_2m") double temperature,
            @JsonProperty("relative_humidity_2m") int humidity,
            @JsonProperty("wind_speed_10m") double windSpeed,
            double precipitation) {}
}
