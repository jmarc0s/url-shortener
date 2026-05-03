package br.com.jmarcos.url_shortener.application.usecase.url;

import java.time.LocalDateTime;

import br.com.jmarcos.url_shortener.application.click.ClickTrackingGateway;
import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Click;
import br.com.jmarcos.url_shortener.domain.Url;

public class RedirectUrlUseCase {
    private final UrlRepository urlRepository;
    private final ClickTrackingGateway clickTrackingGateway;

    public RedirectUrlUseCase(UrlRepository urlRepository, ClickTrackingGateway clickTrackingGateway) {
        this.urlRepository = urlRepository;
        this.clickTrackingGateway = clickTrackingGateway;
    }

    public Url execute(String shortCode, String ipAddress, String userAgent) {
        Url url = urlRepository.findByShortCode(shortCode)
            .orElseThrow(() -> new RuntimeException("URL not found"));

        Click click = new Click(
            null,
            url,
            LocalDateTime.now(),
            ipAddress,
            userAgent
        );

        clickTrackingGateway.track(click);

        return url;
    }
}
