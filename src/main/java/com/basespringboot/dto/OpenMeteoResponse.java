package com.basespringboot.dto;

public record OpenMeteoResponse(
        double latitude,
        double longitude,
        Current current
) {
    public record Current(
            String time,
            double temperature_2m,
            double wind_speed_10m
    ) {}
}