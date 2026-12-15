package com.example.weather_monitor.model;

public record City(Long cityId, String name, double latitude,
                   double longitude, boolean active) {
}
