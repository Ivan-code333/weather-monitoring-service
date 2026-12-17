package com.example.weather_monitor.service;

import com.example.weather_monitor.dto.CityRequest;
import com.example.weather_monitor.exception.NotFoundException;
import com.example.weather_monitor.model.City;
import com.example.weather_monitor.repository.CityRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CityService {
    private static final Logger log =
            LoggerFactory.getLogger(CityService.class);

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public City create(CityRequest r) {
        City saved = cityRepository.insert(r);

        log.info("Создан город: {}", saved.name());
        return saved;
    }

    public City update(long id, CityRequest r) {
        City updated = cityRepository.update(id, r)
                .orElseThrow(() -> new NotFoundException("Город с id " + id + " не найден"));
        log.info("Изменён город с id: {}", id);
        return updated;
    }

    public void delete(long id) {
        if (cityRepository.delete(id) == 0) {
            throw new NotFoundException("Город с id " + id + " не найден");
        }
        log.info("Удалён город с id: {}", id);
    }


    public List<City> getAll() {
        return cityRepository.findAll();
    }

    public City getById(long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Город с id " + id + " не найден"));
    }

}
