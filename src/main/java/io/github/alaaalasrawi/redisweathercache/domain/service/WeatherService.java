package io.github.alaaalasrawi.redisweathercache.domain.service;

import io.github.alaaalasrawi.redisweathercache.application.client.FakeWeatherClient;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
@AllArgsConstructor
public class WeatherService {

    private final FakeWeatherClient client;

    @Cacheable(value = "weather", key = "#city.toLowerCase()")
    public Map<String, Object> getWeather(String city) {
        return client.fetch(city);
    }
}