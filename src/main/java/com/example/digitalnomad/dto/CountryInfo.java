package com.example.digitalnomad.dto;

import java.util.List;

public record CountryInfo(
    String name,
    String capital,
    String region,
    long population,
    List<String> timezones,
    List<String> languages,
    String flagUrl,
    String currencyCode,
    String currencyName
) {}
