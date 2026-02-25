package com.weatherapp.config;

import com.weatherapp.service.CsvProcessorService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CsvProcessorService service;

    public DataLoader(CsvProcessorService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) throws Exception {
        service.processCsvFile();
    }
}