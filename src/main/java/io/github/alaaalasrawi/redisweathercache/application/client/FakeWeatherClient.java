package io.github.alaaalasrawi.redisweathercache.application.client;

import org.springframework.stereotype.Component;
import java.time.Instant;
import java.util.Map;
import java.util.Random;

@Component
public class FakeWeatherClient {

    private final Random random = new Random();

    public Map<String, Object> fetch(String city) {
        slow(); // simulate external API call

        return Map.of(
                "city", city,
                "temperature", 15 + random.nextInt(15),
                "condition", "Sunny",
                "fetchedAt", Instant.now().toString()
        );
    }

    private void slow() {
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
    }
}