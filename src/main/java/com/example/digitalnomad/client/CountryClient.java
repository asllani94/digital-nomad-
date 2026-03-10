package com.example.digitalnomad.client;

import com.example.digitalnomad.dto.CountryInfo;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class CountryClient {

    private final RestTemplate restTemplate;

    public CountryClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public CountryInfo getCountryInfo(String countryCode) {
        String url = String.format(
            "https://restcountries.com/v3.1/alpha/%s",
            countryCode
        );

        try {
            List<Map<String, Object>> response = restTemplate.getForObject(url, List.class);
            return parseResponse(response);
        } catch (Exception e) {
            return new CountryInfo(
                "Unknown", "Unknown", "Unknown", 0,
                List.of(), List.of(), "", "N/A", "N/A"
            );
        }
    }

    @SuppressWarnings("unchecked")
    private CountryInfo parseResponse(List<Map<String, Object>> response) {
        Map<String, Object> country = response.get(0);

        Map<String, Object> nameObj = (Map<String, Object>) country.get("name");
        String name = (String) nameObj.get("common");

        List<String> capitalList = (List<String>) country.get("capital");
        String capital = capitalList != null && !capitalList.isEmpty() ? capitalList.get(0) : "N/A";

        String region = (String) country.get("region");
        long population = ((Number) country.get("population")).longValue();
        List<String> timezones = (List<String>) country.get("timezones");

        Map<String, Object> languages = (Map<String, Object>) country.get("languages");
        List<String> languageList = languages != null 
            ? new ArrayList<>(languages.values().stream().map(Object::toString).toList()) 
            : List.of();

        Map<String, Object> flags = (Map<String, Object>) country.get("flags");
        String flagUrl = flags != null ? (String) flags.get("png") : "";

        Map<String, Map<String, Object>> currencies = (Map<String, Map<String, Object>>) country.get("currencies");
        String currencyCode = "N/A";
        String currencyName = "N/A";
        if (currencies != null && !currencies.isEmpty()) {
            currencyCode = currencies.keySet().iterator().next();
            Map<String, Object> currencyInfo = currencies.get(currencyCode);
            currencyName = (String) currencyInfo.get("name");
        }

        return new CountryInfo(name, capital, region, population, timezones, languageList, flagUrl, currencyCode, currencyName);
    }
}
