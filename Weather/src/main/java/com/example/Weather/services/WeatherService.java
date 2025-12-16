package com.example.Weather.services;

import com.example.Weather.models.Weather;
import com.example.Weather.repository.WeatherRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class WeatherService {

    private WeatherRepo weatherRepo;

    public WeatherService(WeatherRepo weatherRepo) {
        this.weatherRepo = weatherRepo;
    }

    public String getWeatherByCity(String city) {
        System.out.println("Fetching weather for city: " + city);
        Optional<Weather> weather = weatherRepo.findByCity(city);
        return weather.map(Weather::getForecast).orElse("No forecast available");
    }

    public void addWeather(Weather weather) {
        System.out.println("Adding weather for city: " + weather.getCity());
        weatherRepo.save(weather);
        // Additional logic can be added here if needed
    }
}
