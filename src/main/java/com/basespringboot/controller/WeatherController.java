package com.basespringboot.controller;

import com.basespringboot.dto.WeatherResponse;
import com.basespringboot.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping
    public WeatherResponse getWeather(
            @RequestParam(defaultValue = "50.95") double latitude,
            @RequestParam(defaultValue = "1.85") double longitude) {
        return weatherService.getCurrentWeather(latitude, longitude);
    }
}