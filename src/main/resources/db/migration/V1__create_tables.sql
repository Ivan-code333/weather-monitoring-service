CREATE TABLE city (
    city_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    latitude DOUBLE PRECISION NOT NULL CHECK (latitude BETWEEN -90 AND 90),
    longitude DOUBLE PRECISION NOT NULL CHECK (longitude BETWEEN -180 AND 180),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    UNIQUE (name, latitude, longitude)
);

CREATE TABLE measurement (
    measurement_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    city_id BIGINT NOT NULL REFERENCES city (city_id) ON DELETE CASCADE,
    measured_at TIMESTAMPTZ NOT NULL,
    temperature DOUBLE PRECISION NOT NULL,
    humidity INT NOT NULL CHECK (humidity BETWEEN 0 AND 100),
    wind_speed DOUBLE PRECISION NOT NULL CHECK (wind_speed >= 0),
    precipitation DOUBLE PRECISION NOT NULL CHECK (precipitation >= 0)
);

CREATE TABLE alert_rule (
    alert_rule_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    city_id BIGINT NOT NULL REFERENCES city (city_id) ON DELETE CASCADE,
    metric  VARCHAR(20) NOT NULL CHECK (metric IN ('TEMPERATURE', 'HUMIDITY', 'WIND_SPEED', 'PRECIPITATION')),
    operator VARCHAR(2) NOT NULL CHECK (operator IN ('GT', 'LT')),
    threshold DOUBLE PRECISION NOT NULL
);

CREATE UNIQUE INDEX idx_measurement_city_date
    ON measurement (city_id, measured_at);