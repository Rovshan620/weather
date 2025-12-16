package com.example.Weather.controller;

import com.example.Weather.models.Weather;
import com.example.Weather.repository.WeatherRepo;
import com.example.Weather.services.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class WeatherController {

    @Autowired
    WeatherRepo weatherRepo;

    @Autowired
    WeatherService weatherService;

    @GetMapping("/getWeather")
    public String getWeather(@RequestParam String city){
        return "Hello"+ weatherService.getWeatherByCity(city);

    }

    @PostMapping
    public String addWeather(@RequestBody Weather weather){
        weatherService.addWeather(weather);
        return "Weather added successfully";
    }

    @GetMapping("/getAllWeather")
    public List<Weather> getAllWeather(){
        return weatherRepo.findAll();
    }
}
