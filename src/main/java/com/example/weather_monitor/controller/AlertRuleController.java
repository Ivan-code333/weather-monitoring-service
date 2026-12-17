package com.example.weather_monitor.controller;

import com.example.weather_monitor.dto.AlertRuleRequest;
import com.example.weather_monitor.model.AlertRule;
import com.example.weather_monitor.service.AlertRuleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alert-rules")
public class AlertRuleController {
    private final AlertRuleService alertRuleService;

    public AlertRuleController(AlertRuleService alertRuleService) {
        this.alertRuleService = alertRuleService;
    }

    @GetMapping
    public List<AlertRule> getAll() {
        return alertRuleService.getAll();
    }

    @GetMapping("/{id}")
    public AlertRule getById(@PathVariable long id) {
        return alertRuleService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlertRule create(@Valid @RequestBody AlertRuleRequest alertRuleRequest) {
        return alertRuleService.create(alertRuleRequest);
    }

    @PutMapping("/{id}")
    public AlertRule update(@PathVariable long id, @Valid @RequestBody  AlertRuleRequest alertRuleRequest) {
        return alertRuleService.update(id, alertRuleRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        alertRuleService.delete(id);
    }

}
