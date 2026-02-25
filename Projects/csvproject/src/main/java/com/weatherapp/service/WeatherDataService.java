package com.weatherapp.service;

import com.weatherapp.model.WeatherData;
import com.weatherapp.repository.WeatherDataRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class WeatherDataService {

    private final WeatherDataRepository repository;
    private final CsvProcessorService csvProcessorService;

    public WeatherDataService(WeatherDataRepository repository,
                              CsvProcessorService csvProcessorService) {
        this.repository = repository;
        this.csvProcessorService = csvProcessorService;
    }

    public List<WeatherData> getAll(String sortBy, String direction) {
        Sort sort = Sort.by(
                direction.equalsIgnoreCase("desc") ?
                        Sort.Direction.DESC :
                        Sort.Direction.ASC,
                sortBy
        );
        return repository.findAll(sort);
    }

    public Optional<WeatherData> getById(Long id) {
        return repository.findById(id);
    }

    public List<WeatherData> getByLocation(String location) {
        return repository.findByLocation(location);
    }

    public List<WeatherData> getByDateRange(LocalDate start, LocalDate end) {
        return repository.findByDateBetween(start, end);
    }

    public List<WeatherData> getByWeatherCondition(String condition) {
        return repository.findByWeatherCondition(condition);
    }

    public List<String> getAllLocations() {
        return repository.findAllDistinctLocations();
    }

    public List<String> getAllWeatherConditions() {
        return repository.findAllDistinctWeatherConditions();
    }

    public int loadData() throws Exception {
        return csvProcessorService.processCsvFile();
    }

    public void clearData() {
        csvProcessorService.clearAllData();
    }

    public long getRecordCount() {
        return csvProcessorService.getRecordCount();
    }
}