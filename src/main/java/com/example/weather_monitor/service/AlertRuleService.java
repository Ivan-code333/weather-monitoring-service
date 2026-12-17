package com.example.weather_monitor.service;

import com.example.weather_monitor.dto.AlertRuleRequest;
import com.example.weather_monitor.exception.NotFoundException;
import com.example.weather_monitor.model.AlertRule;
import com.example.weather_monitor.repository.AlertRuleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertRuleService {
    private static final Logger log =
            LoggerFactory.getLogger(AlertRuleService.class);

    private final AlertRuleRepository alertRuleRepository;

    public AlertRuleService(AlertRuleRepository alertRuleRepository) {
        this.alertRuleRepository = alertRuleRepository;
    }

    public List<AlertRule> getAll() {
        return alertRuleRepository.findAll();
    }

    public AlertRule getById(long id) {
        return alertRuleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Правило с id " + id + " не найдено"));
    }

    public AlertRule create(AlertRuleRequest alertRuleRequest) {
        AlertRule saved = alertRuleRepository.insert(alertRuleRequest);

        log.info("Создано правило для города c id {}", saved.cityId());
        return saved;
    }

    public AlertRule update(long id, AlertRuleRequest alertRuleRequest) {
        AlertRule updated = alertRuleRepository.update(id, alertRuleRequest)
                .orElseThrow(() -> new NotFoundException("Правило с id " + id + " не найдено"));

        log.info("Изменено правило для города c id {}", updated.cityId());
        return updated;
    }

    public void delete(long id) {
        if (alertRuleRepository.delete(id) == 0) {
            throw new NotFoundException("Правило с id " + id + " не найдено");
        }
        log.info("Удалёно правило с id: {}", id);
    }

}
