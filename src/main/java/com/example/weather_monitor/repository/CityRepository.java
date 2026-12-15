package com.example.weather_monitor.repository;

import com.example.weather_monitor.dto.CityRequest;
import com.example.weather_monitor.model.City;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CityRepository {
    private final JdbcClient jdbc;

    public CityRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<City> findById(long id) {
        return jdbc.sql("SELECT * FROM city WHERE city_id = :id")
                .param("id", id)
                .query(City.class)
                .optional();
    }

    public City insert(CityRequest r) {
        return jdbc.sql("""
                INSERT INTO city (name, latitude, longitude, active)
                VALUES (:name, :lat, :lon, :active)
                RETURNING *""")
                .param("name", r.name())
                .param("lat", r.latitude())
                .param("lon", r.longitude())
                .param("active", r.active())
                .query(City.class)
                .single();
    }
}
