package com.example.weather_monitor.controller;

import com.example.weather_monitor.model.AlertRule;
import com.example.weather_monitor.model.Measurement;
import com.example.weather_monitor.service.WeatherService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @PostMapping("/weather/fetch")
    public int fetch() {
        return weatherService.collectAll();
    }

    @GetMapping("/cities/{cityId}/measurements")
    public List<Measurement> history(
            @PathVariable long cityId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime from,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime to) {
        return weatherService.getHistory(cityId, from, to);
    }

    @GetMapping("/cities/{cityId}/alerts")
    public List<AlertRule> alerts(@PathVariable long cityId) {
        return weatherService.getTriggeredAlerts(cityId);
    }


}
