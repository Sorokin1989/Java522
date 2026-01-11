package ru.top.homework12.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import ru.top.homework12.model.WeatherApiResponse;

@Component
public class RestUtils {
    //https://api.openweathermap.org/data/2.5/weather?q=Moscow&appid=5c72e406f798334b62446086261fbc4f

    @Value("${weather.api.baseUrl}")
    String baseUrl;

    @Value("${weather.api.apiId}")
    String apiId;

    @Value("${weather.api.tempCel}")
    String tempCel;

    //        @Autowired
//        RestTemplate restTemplate;
    RestTemplate restTemplate;

    @Autowired
    public RestUtils(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;


    }

    public WeatherApiResponse search(String cityName) {


        String url = baseUrl + "data/2.5/weather?q=" + cityName + "&" + tempCel + "&appid=" + apiId;

        try {
            ResponseEntity<WeatherApiResponse> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, WeatherApiResponse.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                WeatherApiResponse result = response.getBody();
                if (result != null) {
                    return result;
                }
            }

            return null;

        } catch (Exception e) {
            System.out.println("Ошибка в RestUtils для города '" + cityName + "': " + e.getMessage());
            return null;
        }
    }

}
