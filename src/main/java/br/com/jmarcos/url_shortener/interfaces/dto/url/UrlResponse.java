package br.com.jmarcos.url_shortener.interfaces.dto.url;

import java.time.LocalDateTime;

public record UrlResponse (Long id, String originalUrl, String shortUrl, LocalDateTime createdAt) {
    
}
