package br.com.jmarcos.url_shortener.infrastructure.cache;

import java.util.Optional;

public interface UrlCacheGateway {

    Optional<String> get(String shortCode);

    void save(
        String shortCode,
        String originalUrl
    );

    void delete(String shortCode);
}
