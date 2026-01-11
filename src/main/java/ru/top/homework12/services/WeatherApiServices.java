package ru.top.homework12.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.top.homework12.dto.SimpleWeatherDto;
import ru.top.homework12.model.WeatherApiResponse;
import ru.top.homework12.utils.RestUtils;

@Service
public class WeatherApiServices {

    @Autowired
    RestUtils restUtils;


    public ResponseEntity<WeatherApiResponse> search(String cityName) {

        if (cityName == null || cityName.trim().isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        cityName = cityName.toLowerCase().trim();


        var result = restUtils.search(cityName);


        if (result == null || result.getCityName() == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Все ошибки = 404
        }

        return new ResponseEntity<>(result, HttpStatus.OK);
    }


    public ResponseEntity<SimpleWeatherDto> getSimpleWeatherDto(String cityName) {
        if (cityName == null || cityName.trim().isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        cityName = cityName.toLowerCase().trim();

        var result=restUtils.search(cityName);
        if (result == null || result.getCityName() == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        SimpleWeatherDto dto=result.convertToDto();
        if (dto == null) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

       return new ResponseEntity<>(dto, HttpStatus.OK);

    }



}
