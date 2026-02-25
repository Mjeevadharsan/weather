package com.weatherapp.service;

import com.opencsv.CSVReader;
import com.weatherapp.model.WeatherData;
import com.weatherapp.repository.WeatherDataRepository;
import org.springframework.stereotype.Service;

import java.io.InputStreamReader;
import java.time.LocalDate;

@Service
public class CsvProcessorService {

    private final WeatherDataRepository repository;

    public CsvProcessorService(WeatherDataRepository repository) {
        this.repository = repository;
    }

    public int processCsvFile() throws Exception {

        CSVReader reader = new CSVReader(
                new InputStreamReader(
                        getClass().getResourceAsStream("/weather_data.csv")
                )
        );

        String[] line;
        int count = 0;

        reader.readNext(); // skip header

        while ((line = reader.readNext()) != null) {

            WeatherData data = new WeatherData();

            data.setDate(LocalDate.parse(line[0]));
            data.setLocation(line[1]);
            data.setLatitude(Double.parseDouble(line[2]));
            data.setLongitude(Double.parseDouble(line[3]));
            data.setTemperature(Double.parseDouble(line[4]));
            data.setHumidity(Integer.parseInt(line[5]));
            data.setWindSpeed(Double.parseDouble(line[6]));
            data.setWeatherCondition(line[7]);
            data.setPrecipitation(Double.parseDouble(line[8]));
            data.setPressure(Double.parseDouble(line[9]));

            repository.save(data);
            count++;
        }

        return count;
    }

    public void clearAllData() {
        repository.deleteAll();
    }

    public long getRecordCount() {
        return repository.count();
    }
}