package com.example.digitalnomad.dto;

public record ExchangeRateInfo(
    String baseCurrency,
    String targetCurrency,
    double rate,
    String lastUpdated
) {}
