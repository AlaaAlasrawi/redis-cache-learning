package io.github.alaaalasrawi.redisweathercache.application.controllers;

import io.github.alaaalasrawi.redisweathercache.domain.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    public Map<String, Object> get(@RequestParam String city) {
        long start = System.currentTimeMillis();
        Map<String, Object> result = weatherService.getWeather(city);
        long took = System.currentTimeMillis() - start;

        Map<String, Object> response = new HashMap<>(result);
        response.put("serverTookMs", took);
        return response;
    }

}
