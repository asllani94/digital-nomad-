package com.example.digitalnomad.dto;

public record WeatherInfo(
    double temperature,
    String condition,
    String description,
    int humidity,
    double windSpeed,
    String countryCode
) {}
