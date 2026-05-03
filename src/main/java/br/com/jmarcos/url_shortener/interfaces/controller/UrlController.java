package br.com.jmarcos.url_shortener.interfaces.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.jmarcos.url_shortener.application.usecase.url.RedirectUrlUseCase;
import br.com.jmarcos.url_shortener.application.usecase.url.SetActiveUrlStatusUseCase;
import br.com.jmarcos.url_shortener.application.usecase.url.ShortenUrlUseCase;
import br.com.jmarcos.url_shortener.application.usecase.url.UpdateUrlUseCase;
import br.com.jmarcos.url_shortener.domain.Url;
import br.com.jmarcos.url_shortener.interfaces.dto.url.ShortenUrlRequest;
import br.com.jmarcos.url_shortener.interfaces.dto.url.UrlResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/urls")
public class UrlController {
    
    private final ShortenUrlUseCase shortenUrlUseCase;
    private final RedirectUrlUseCase redirectUseCase;
    private final SetActiveUrlStatusUseCase setActiveUrlStatusUseCase;
    private final UpdateUrlUseCase updateUrlUseCase;

    public UrlController(ShortenUrlUseCase shortenUrlUseCase, RedirectUrlUseCase redirectUseCase, SetActiveUrlStatusUseCase setActiveUrlStatusUseCase, UpdateUrlUseCase updateUrlUseCase) {
        this.shortenUrlUseCase = shortenUrlUseCase;
        this.redirectUseCase = redirectUseCase;
        this.setActiveUrlStatusUseCase = setActiveUrlStatusUseCase;
        this.updateUrlUseCase = updateUrlUseCase;
    }

    @PostMapping("/shorten")
    public ResponseEntity<UrlResponse> shorten(@Valid @RequestBody ShortenUrlRequest request) {

        Url url = this.shortenUrlUseCase.execute(request.url());

        return ResponseEntity.ok(new UrlResponse(url.getId(), url.getOriginalUrl(), url.getShortCode(), url.getCreatedAt()));
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code, HttpServletRequest httpRequest) {

        Url url = this.redirectUseCase.execute(code, httpRequest.getRemoteAddr(), httpRequest.getHeader("User-Agent"));

        return ResponseEntity
                .status(302)
                .location(URI.create(url.getOriginalUrl()))
                .build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> setStatus(@PathVariable Long id, @RequestParam(name = "is-active") Boolean isActive) {

        this.setActiveUrlStatusUseCase.execute(id, isActive);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UrlResponse> update(@PathVariable Long id, @Valid @RequestBody ShortenUrlRequest request) {

        Url url = this.updateUrlUseCase.execute(id, request.url());

        return ResponseEntity.ok(new UrlResponse(url.getId(), url.getOriginalUrl(), url.getShortCode(), url.getCreatedAt()));
    }

}
