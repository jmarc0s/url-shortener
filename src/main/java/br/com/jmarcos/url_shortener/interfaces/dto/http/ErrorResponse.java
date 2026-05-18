package br.com.jmarcos.url_shortener.interfaces.dto.http;

import java.time.LocalDateTime;

public record ErrorResponse(
        String message,
        Integer status,
        LocalDateTime timestamp
) {
}
