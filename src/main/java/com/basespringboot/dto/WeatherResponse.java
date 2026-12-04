package com.basespringboot.dto;

public record WeatherResponse(
        double latitude,
        double longitude,
        String time,
        double temperature,
        double windSpeed,
        boolean goodForRunning
) {}