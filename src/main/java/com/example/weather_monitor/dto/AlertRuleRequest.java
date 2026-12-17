package com.example.weather_monitor.dto;

import jakarta.validation.constraints.*;

public record AlertRuleRequest(
        @NotNull @Positive Long cityId,
        @NotBlank @Pattern(regexp = "TEMPERATURE|HUMIDITY|WIND_SPEED|PRECIPITATION",
                message = "Допустимые значения: TEMPERATURE, HUMIDITY, WIND_SPEED, PRECIPITATION")
        String metric,
        @NotBlank @Pattern(regexp = "GT|LT", message = "Допустимые значения: GT, LT")
        String operator,
        @NotNull Double threshold) {}
