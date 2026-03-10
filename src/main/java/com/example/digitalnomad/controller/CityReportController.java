package com.example.digitalnomad.controller;

import com.example.digitalnomad.dto.CityReport;
import com.example.digitalnomad.service.CityReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CityReportController {

    private final CityReportService cityReportService;

    public CityReportController(CityReportService cityReportService) {
        this.cityReportService = cityReportService;
    }

    /**
     * Get a city travel report for digital nomads.
     * 
     * @param city        The city name (e.g., "Lisbon", "Bangkok")
     * @param homeCurrency The user's home currency code (e.g., "USD", "EUR")
     * @return Aggregated city report with weather, exchange rate, and country info
     */
    @GetMapping("/city-report/{city}")
    public CityReport getCityReport(
            @PathVariable String city,
            @RequestParam(defaultValue = "USD") String homeCurrency) {
        return cityReportService.getCityReport(city, homeCurrency);
    }
}
