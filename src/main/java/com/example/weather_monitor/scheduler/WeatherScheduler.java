package com.example.weather_monitor.scheduler;

import com.example.weather_monitor.service.WeatherService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class WeatherScheduler {
    private final WeatherService weatherService;

    public WeatherScheduler(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @Scheduled(initialDelayString = "PT10S", fixedDelayString = "${weather.fetch-interval}")
    public void collectWeatherData() {
        weatherService.collectAll();
    }
}
