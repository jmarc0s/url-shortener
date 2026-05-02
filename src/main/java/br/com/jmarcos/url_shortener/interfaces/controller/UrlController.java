package br.com.jmarcos.url_shortener.interfaces.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.jmarcos.url_shortener.application.usecase.url.ShortenUrlUseCase;
import br.com.jmarcos.url_shortener.domain.Url;
import br.com.jmarcos.url_shortener.interfaces.dto.url.ShortenUrlRequest;
import br.com.jmarcos.url_shortener.interfaces.dto.url.UrlResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/urls")
public class UrlController {
    
    private final ShortenUrlUseCase shortenUrlUseCase;

    public UrlController(ShortenUrlUseCase shortenUrlUseCase) {
        this.shortenUrlUseCase = shortenUrlUseCase;
    }

    @PostMapping("/shorten")
    public ResponseEntity<UrlResponse> shorten(@Valid @RequestBody ShortenUrlRequest request) {

        Url url = this.shortenUrlUseCase.execute(request.url());

        return ResponseEntity.ok(new UrlResponse(url.getId(), url.getOriginalUrl(), url.getShortCode(), url.getCreatedAt()));
    }

}
