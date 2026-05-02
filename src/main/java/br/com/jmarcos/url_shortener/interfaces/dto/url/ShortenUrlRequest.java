package br.com.jmarcos.url_shortener.interfaces.dto.url;

import jakarta.validation.constraints.NotBlank;

public record ShortenUrlRequest (@NotBlank String url) {
    
}
