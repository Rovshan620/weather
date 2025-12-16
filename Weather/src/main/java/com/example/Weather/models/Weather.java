package com.example.Weather.models;

import jakarta.persistence.*;
import jdk.jfr.Name;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "weather")
@Name("Weather")
@ToString
@Getter
@Setter
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column( name = "city", nullable = false)
    private String city;
    @Column( name = "forecast", nullable = false)
    private String forecast;

}
