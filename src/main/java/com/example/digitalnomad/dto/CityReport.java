package com.example.digitalnomad.dto;

import java.time.Instant;

public record CityReport(
    String city,
    WeatherInfo weather,
    ExchangeRateInfo exchangeRate,
    CountryInfo country,
    Instant generatedAt
) {}
