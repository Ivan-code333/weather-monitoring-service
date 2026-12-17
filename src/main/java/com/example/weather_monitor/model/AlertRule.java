package com.example.weather_monitor.model;

public record AlertRule(long alertRuleId, long cityId, String metric,
                        String operator, double threshold) {}
