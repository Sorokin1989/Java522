package ru.top.homework12.dto;

import ru.top.homework12.model.WeatherApiResponse;

public class SimpleWeatherDto {
    private String cityName;
    private String country;
    private Double temp;
    private String weather;
    private Integer humidity;
    private Double windSpeed;

    public SimpleWeatherDto(String cityName, String country, Double temp, String weather, Integer humidity, Double windSpeed) {
        this.cityName = cityName;
        this.country = country;
        this.temp = temp;
        this.weather = weather;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Double getTemp() {
        return temp;
    }

    public void setTemp(Double temp) {
        this.temp = temp;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public Integer getHumidity() {
        return humidity;
    }

    public void setHumidity(Integer humidity) {
        this.humidity = humidity;
    }

    public Double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(Double windSpeed) {
        this.windSpeed = windSpeed;
    }


}
