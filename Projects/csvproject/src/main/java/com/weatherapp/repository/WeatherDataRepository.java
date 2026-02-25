package com.weatherapp.repository;

import com.weatherapp.model.WeatherData;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface WeatherDataRepository
        extends JpaRepository<WeatherData, Long>,
                JpaSpecificationExecutor<WeatherData> {

    List<WeatherData> findByLocation(String location);

    List<WeatherData> findByDateBetween(LocalDate startDate, LocalDate endDate);

    List<WeatherData> findByWeatherCondition(String weatherCondition);

    List<WeatherData> findByLocationAndDate(String location, LocalDate date);

    @Query("SELECT DISTINCT w.location FROM WeatherData w")
    List<String> findAllDistinctLocations();

    @Query("SELECT DISTINCT w.weatherCondition FROM WeatherData w")
    List<String> findAllDistinctWeatherConditions();
}