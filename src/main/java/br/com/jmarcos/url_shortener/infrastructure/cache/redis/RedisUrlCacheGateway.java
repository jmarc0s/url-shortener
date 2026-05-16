package br.com.jmarcos.url_shortener.infrastructure.cache.redis;

import java.time.Duration;
import java.util.Optional;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import br.com.jmarcos.url_shortener.infrastructure.cache.UrlCacheGateway;

@Service
public class RedisUrlCacheGateway implements UrlCacheGateway{

    private final RedisTemplate<String, String> redisTemplate;
    private static final String PREFIX = "url:";

    public RedisUrlCacheGateway(
            RedisTemplate<String, String> redisTemplate
    ) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public Optional<String> get(String shortCode) {
        
        String value = redisTemplate
                .opsForValue()
                .get(PREFIX + shortCode);

        return Optional.ofNullable(value);
    }

    @Override
    public void save(String shortCode, String originalUrl) {
        redisTemplate.opsForValue().set(
                PREFIX + shortCode,
                originalUrl,
                Duration.ofHours(1)
        );
    }

    @Override
    public void delete(String shortCode) {
        redisTemplate.delete(PREFIX + shortCode);
    }
}
