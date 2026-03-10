package com.example.digitalnomad.client;

import com.example.digitalnomad.dto.WeatherInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
public class WeatherClient {

    private final RestTemplate restTemplate;
    private final String apiKey;

    public WeatherClient(RestTemplate restTemplate,
                         @Value("${api.openweathermap.key:demo}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    public WeatherInfo getWeather(String city) {
        String url = String.format(
            "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric",
            city, apiKey
        );

        try {
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            return parseResponse(response);
        } catch (Exception e) {
            return new WeatherInfo(0, "unavailable", e.getMessage(), 0, 0, null);
        }
    }

    @SuppressWarnings("unchecked")
    private WeatherInfo parseResponse(Map<String, Object> response) {
        Map<String, Object> main = (Map<String, Object>) response.get("main");
        List<Map<String, Object>> weatherList = (List<Map<String, Object>>) response.get("weather");
        Map<String, Object> wind = (Map<String, Object>) response.get("wind");
        Map<String, Object> sys = (Map<String, Object>) response.get("sys");

        double temp = ((Number) main.get("temp")).doubleValue();
        int humidity = ((Number) main.get("humidity")).intValue();
        String condition = (String) weatherList.get(0).get("main");
        String description = (String) weatherList.get(0).get("description");
        double windSpeed = ((Number) wind.get("speed")).doubleValue();
        String countryCode = (String) sys.get("country");

        return new WeatherInfo(temp, condition, description, humidity, windSpeed, countryCode);
    }
}
