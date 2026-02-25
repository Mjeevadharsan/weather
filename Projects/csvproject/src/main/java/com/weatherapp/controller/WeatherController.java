package com.weatherapp.controller;

import com.weatherapp.model.WeatherData;
import com.weatherapp.service.WeatherDataService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherDataService service;

    public WeatherController(WeatherDataService service) {
        this.service = service;
    }

    @GetMapping
    public List<WeatherData> getAll(
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return service.getAll(sortBy, direction);
    }

    @GetMapping("/location/{location}")
    public List<WeatherData> byLocation(@PathVariable String location) {
        return service.getByLocation(location);
    }

    @GetMapping("/date")
    public List<WeatherData> byDateRange(
            @RequestParam String start,
            @RequestParam String end) {
        return service.getByDateRange(
                LocalDate.parse(start),
                LocalDate.parse(end)
        );
    }

    @PostMapping("/load")
    public String loadData() throws Exception {
        return service.loadData() + " records loaded.";
    }

    @DeleteMapping("/clear")
    public String clearData() {
        service.clearData();
        return "All data cleared.";
    }

    @GetMapping("/count")
    public long count() {
        return service.getRecordCount();
    }
}