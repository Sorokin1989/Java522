package ru.top.homework12.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.top.homework12.dto.SimpleWeatherDto;
import ru.top.homework12.model.WeatherApiResponse;
import ru.top.homework12.services.WeatherApiServices;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    @Autowired
    WeatherApiServices weatherApiServices;

    public WeatherController() {
    }

    //model
    //https://api.openweathermap.org/data/2.5/weather?q=Moscow&appid=5c72e406f798334b62446086261fbc4f
    @GetMapping("/search/{name}")
    public ResponseEntity<WeatherApiResponse> search(@PathVariable("name") String cityName) {
        return weatherApiServices.search(cityName);
    }

    //dto
    @GetMapping("/simple/{name}")
    public ResponseEntity<SimpleWeatherDto> simple(@PathVariable("name") String cityName) {
        return weatherApiServices.getSimpleWeatherDto(cityName);

    }
}
