package com.example.weather_monitor.repository;

import com.example.weather_monitor.model.Measurement;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class MeasurementRepository {
    private final JdbcClient jdbc;

    public MeasurementRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public int insert(long cityId, OffsetDateTime measuredAt, double temperature,
                      int humidity, double windSpeed, double precipitation) {
        return jdbc.sql("""
                    INSERT INTO measurement (city_id, measured_at, temperature,
                                             humidity, wind_speed, precipitation)
                    VALUES (:city_id, :measured_at, :temperature,
                            :humidity, :wind_speed, :precipitation)
                    ON CONFLICT (city_id, measured_at) DO NOTHING
                    """)
                .param("city_id", cityId)
                .param("measured_at", measuredAt)
                .param("temperature", temperature)
                .param("humidity", humidity)
                .param("wind_speed", windSpeed)
                .param("precipitation", precipitation)
                .update();
    }

    public List<Measurement> findByCity(long cityId, OffsetDateTime from, OffsetDateTime to) {
        return jdbc.sql("""
            SELECT *
            FROM measurement
            WHERE city_id = :cityId
              AND measured_at >= :from
              AND measured_at <= :to
            ORDER BY measured_at
            """)
                .param("cityId", cityId)
                .param("from", from)
                .param("to", to)
                .query(Measurement.class)
                .list();
    }

    public Optional<Measurement> findLatest(long cityId) {
        return jdbc.sql("""
                        SELECT * FROM measurement
                        WHERE city_id = :cityId
                        ORDER BY measured_at DESC
                        LIMIT 1
                        """)
                .param("cityId", cityId)
                .query(Measurement.class)
                .optional();
    }
}
