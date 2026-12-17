package com.example.weather_monitor.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.net.http.HttpClient;
import java.time.Duration;

@Component
public class OpenMeteoClient {
    private final RestClient restClient;

    public OpenMeteoClient(@Value("${weather.api-url}") String apiUrl) {
        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5)).build();
        JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory(httpClient);
        factory.setReadTimeout(Duration.ofSeconds(10));
        this.restClient = RestClient.builder()
                .baseUrl(apiUrl).requestFactory(factory).build();
    }

    public OpenMeteoResponse.Current fetchCurrent(double lat, double lon) {
        OpenMeteoResponse response = restClient.get()
                .uri(u -> u.path("/v1/forecast")
                        .queryParam("latitude", lat)
                        .queryParam("longitude", lon)
                        .queryParam("current",
                                "temperature_2m,relative_humidity_2m,wind_speed_10m,precipitation")
                        .queryParam("timezone", "GMT")
                        .build())
                .retrieve()
                .body(OpenMeteoResponse.class);
        if (response == null || response.current() == null) {
            throw new IllegalStateException("Пустой ответ от Open-Meteo");
        }
        return response.current();
    }
}