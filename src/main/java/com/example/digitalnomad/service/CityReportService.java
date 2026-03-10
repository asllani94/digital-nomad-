package com.example.digitalnomad.service;

import com.example.digitalnomad.client.CountryClient;
import com.example.digitalnomad.client.ExchangeRateClient;
import com.example.digitalnomad.client.WeatherClient;
import com.example.digitalnomad.dto.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

@Service
public class CityReportService {

    private final WeatherClient weatherClient;
    private final ExchangeRateClient exchangeRateClient;
    private final CountryClient countryClient;
    private final ExecutorService executorService;

    public CityReportService(WeatherClient weatherClient,
                             ExchangeRateClient exchangeRateClient,
                             CountryClient countryClient,
                             ExecutorService executorService) {
        this.weatherClient = weatherClient;
        this.exchangeRateClient = exchangeRateClient;
        this.countryClient = countryClient;
        this.executorService = executorService;
    }

    public CityReport getCityReport(String city, String homeCurrency) {
        // First fetch weather to get the country code
        WeatherInfo weatherInfo = weatherClient.getWeather(city);
        String countryCode = weatherInfo.countryCode();

        // Then fetch country and exchange rate in parallel
        Future<CountryInfo> countryFuture = executorService.submit(
            () -> countryClient.getCountryInfo(countryCode)
        );

        try {
            CountryInfo countryInfo = countryFuture.get();
            String targetCurrency = countryInfo.currencyCode();

            ExchangeRateInfo exchangeRateInfo = exchangeRateClient.getExchangeRate(homeCurrency, targetCurrency);

            return new CityReport(city, weatherInfo, exchangeRateInfo, countryInfo, Instant.now());

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate city report", e);
        }
    }
}
