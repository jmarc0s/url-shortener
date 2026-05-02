package br.com.jmarcos.url_shortener.interfaces.controller;

import java.lang.ProcessBuilder.Redirect;
import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.jmarcos.url_shortener.application.usecase.url.RedirectUrlUseCase;
import br.com.jmarcos.url_shortener.application.usecase.url.ShortenUrlUseCase;
import br.com.jmarcos.url_shortener.domain.Url;
import br.com.jmarcos.url_shortener.interfaces.dto.url.ShortenUrlRequest;
import br.com.jmarcos.url_shortener.interfaces.dto.url.UrlResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/urls")
public class UrlController {
    
    private final ShortenUrlUseCase shortenUrlUseCase;
    private final RedirectUrlUseCase redirectUseCase;

    public UrlController(ShortenUrlUseCase shortenUrlUseCase, RedirectUrlUseCase redirectUseCase) {
        this.shortenUrlUseCase = shortenUrlUseCase;
        this.redirectUseCase = redirectUseCase;
    }

    @PostMapping("/shorten")
    public ResponseEntity<UrlResponse> shorten(@Valid @RequestBody ShortenUrlRequest request) {

        Url url = this.shortenUrlUseCase.execute(request.url());

        return ResponseEntity.ok(new UrlResponse(url.getId(), url.getOriginalUrl(), url.getShortCode(), url.getCreatedAt()));
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {

        Url url = this.redirectUseCase.execute(code);

        return ResponseEntity
                .status(302)
                .location(URI.create(url.getOriginalUrl()))
                .build();
    }

}
