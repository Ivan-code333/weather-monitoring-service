package com.example.weather_monitor.service;

import com.example.weather_monitor.client.OpenMeteoClient;
import com.example.weather_monitor.client.OpenMeteoResponse;
import com.example.weather_monitor.exception.NotFoundException;
import com.example.weather_monitor.model.AlertRule;
import com.example.weather_monitor.model.City;
import com.example.weather_monitor.model.Measurement;
import com.example.weather_monitor.repository.AlertRuleRepository;
import com.example.weather_monitor.repository.CityRepository;
import com.example.weather_monitor.repository.MeasurementRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class WeatherService {
    private final CityRepository cityRepository;
    private final OpenMeteoClient openMeteoClient;
    private final MeasurementRepository measurementRepository;
    private final AlertRuleRepository alertRuleRepository;
    private static final Logger log =
            LoggerFactory.getLogger(WeatherService.class);

    public WeatherService(CityRepository cityRepository,
                          OpenMeteoClient openMeteoClient,
                          MeasurementRepository measurementRepository,
                          AlertRuleRepository alertRuleRepository) {
        this.cityRepository = cityRepository;
        this.openMeteoClient = openMeteoClient;
        this.measurementRepository = measurementRepository;
        this.alertRuleRepository = alertRuleRepository;
    }

    public int collectAll() {
        List<City> activeCities = cityRepository.findActive();
        int saved = 0;

        for (City city: activeCities) {
            try {
                OpenMeteoResponse.Current current = openMeteoClient
                        .fetchCurrent(city.latitude(), city.longitude());
                LocalDateTime time = LocalDateTime.parse(current.time());

                saved += measurementRepository.insert(city.cityId(), time.atOffset(ZoneOffset.UTC),
                        current.temperature(), current.humidity(),
                        current.windSpeed(), current.precipitation());
            } catch(RestClientException | DataAccessException |
                    DateTimeParseException | IllegalStateException e) {
                log.error("Не удалось собрать погоду для города с id {}",
                        city.cityId(), e);
            }
        }
        return saved;
    }

    public List<Measurement> getHistory(long cityId, OffsetDateTime from, OffsetDateTime to) {
        cityRepository.findById(cityId)
                .orElseThrow(() -> new NotFoundException("Город с id " + cityId + " не найден"));
        if (from == null && to == null) {
            to = OffsetDateTime.now();
            from = to.minusHours(24);
        } else if (from == null) {
            from = to.minusHours(24);
        } else if (to == null) {
            to = OffsetDateTime.now();
        }

        return measurementRepository.findByCity(cityId, from, to);
    }

    public List<AlertRule> getTriggeredAlerts(long cityId) {
        cityRepository.findById(cityId)
                .orElseThrow(() -> new NotFoundException("Город с id " + cityId + " не найден"));
        Optional<Measurement> last = measurementRepository.findLatest(cityId);
        if (last.isEmpty()) {
            return List.of();
        }
        List<AlertRule> alertRules = alertRuleRepository.findByCityId(cityId);
        List<AlertRule> triggeredAlerts = new ArrayList<>();
        for (AlertRule alertRule: alertRules) {
            if (isTriggered(alertRule, last.get())) {
                triggeredAlerts.add(alertRule);
            }
        }
        return triggeredAlerts;
    }


    public boolean isTriggered(AlertRule rule, Measurement m) {
        double value = switch (rule.metric()) {
            case "TEMPERATURE" -> m.temperature();
            case "HUMIDITY" -> m.humidity();
            case "WIND_SPEED" -> m.windSpeed();
            case "PRECIPITATION" -> m.precipitation();
            default -> throw new IllegalArgumentException("Неизвестный показатель");
        };

        return switch (rule.operator()) {
            case "GT" -> value > rule.threshold();
            case "LT" -> value < rule.threshold();
            default -> throw new IllegalArgumentException("Неизвестный оператор");
        };
    }

}




