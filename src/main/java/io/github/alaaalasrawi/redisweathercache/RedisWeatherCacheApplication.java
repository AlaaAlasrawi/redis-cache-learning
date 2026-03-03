package io.github.alaaalasrawi.redisweathercache;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class RedisWeatherCacheApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisWeatherCacheApplication.class, args);
	}

}
