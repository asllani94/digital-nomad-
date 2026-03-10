package com.example.digitalnomad.client;

import com.example.digitalnomad.dto.ExchangeRateInfo;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class ExchangeRateClient {

    private final RestTemplate restTemplate;

    public ExchangeRateClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ExchangeRateInfo getExchangeRate(String baseCurrency, String targetCurrency) {
        String url = String.format(
            "https://api.exchangerate-api.com/v4/latest/%s",
            baseCurrency
        );

        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            return parseResponse(response, baseCurrency, targetCurrency);
        } catch (Exception e) {
            return new ExchangeRateInfo(baseCurrency, targetCurrency, 0.0, "unavailable");
        }
    }

    @SuppressWarnings("unchecked")
    private ExchangeRateInfo parseResponse(Map<String, Object> response, String base, String target) {
        Map<String, Number> rates = (Map<String, Number>) response.get("rates");
        double rate = rates.containsKey(target) ? rates.get(target).doubleValue() : 0.0;
        String date = (String) response.get("date");
        return new ExchangeRateInfo(base, target, rate, date);
    }
}
