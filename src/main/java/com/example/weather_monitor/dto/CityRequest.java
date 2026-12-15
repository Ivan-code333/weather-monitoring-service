package com.example.weather_monitor.dto;

import jakarta.validation.constraints.*;

public record CityRequest(@NotBlank @Size(max = 100) String name,
                          @NotNull @DecimalMin("-90") @DecimalMax("90") Double latitude,
                          @NotNull @DecimalMin("-180") @DecimalMax("180") Double longitude,
                          @NotNull Boolean active) {
}
