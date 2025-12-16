package com.example.Weather.repository;

import com.example.Weather.models.Weather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface WeatherRepo extends JpaRepository<Weather,Long> {

    Optional<Weather> findByCity(String city);
}
