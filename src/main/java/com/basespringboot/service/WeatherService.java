package com.basespringboot.service;

import com.basespringboot.dto.OpenMeteoResponse;
import com.basespringboot.dto.WeatherResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {

    private final RestClient restClient = RestClient.create("https://api.open-meteo.com");

    public WeatherResponse getCurrentWeather(double latitude, double longitude) {
        OpenMeteoResponse response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/forecast")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("current", "temperature_2m,wind_speed_10m")
                        .build())
                .retrieve()
                .body(OpenMeteoResponse.class);

        double temperature = response.current().temperature_2m();
        double wind = response.current().wind_speed_10m();
        boolean goodForRunning = temperature >= 5 && temperature <= 25 && wind < 30;

        return new WeatherResponse(latitude, longitude, response.current().time(),
                temperature, wind, goodForRunning);
    }
}