package br.com.jmarcos.url_shortener.application.usecase.url;

import java.time.LocalDateTime;

import br.com.jmarcos.url_shortener.application.click.ClickTrackingGateway;
import br.com.jmarcos.url_shortener.application.exceptions.ResourceNotFoundException;
import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Click;
import br.com.jmarcos.url_shortener.domain.Url;
import br.com.jmarcos.url_shortener.infrastructure.cache.UrlCacheGateway;

public class RedirectUrlUseCase {
    private final UrlRepository urlRepository;
    private final ClickTrackingGateway clickTrackingGateway;
    private final UrlCacheGateway urlCacheGateway;

    public RedirectUrlUseCase(UrlRepository urlRepository, ClickTrackingGateway clickTrackingGateway, UrlCacheGateway urlCacheGateway) {
        this.urlRepository = urlRepository;
        this.clickTrackingGateway = clickTrackingGateway;
        this.urlCacheGateway = urlCacheGateway;
    }

    public Url execute(String shortCode, String ipAddress, String userAgent) {
        String originalUrl = urlCacheGateway.get(shortCode)
            .orElseGet(() -> this.findInDatabaseOrThrow(shortCode, ipAddress, userAgent));

        return new Url(
            null,
            originalUrl,
            shortCode,
            null,
            true
        );
    }

    private String findInDatabaseOrThrow(String shortCode, String ipAddress, String userAgent) {
        Url foundUrl = urlRepository.findByShortCode(shortCode)
            .orElseThrow(() -> new ResourceNotFoundException("URL not found"));

        clickTrackingGateway.track(new Click(
            null,
            foundUrl,
            LocalDateTime.now(),
            ipAddress,
            userAgent
        ));

        urlCacheGateway.save(shortCode, foundUrl.getOriginalUrl());

        return foundUrl.getOriginalUrl();
    }
    
}
