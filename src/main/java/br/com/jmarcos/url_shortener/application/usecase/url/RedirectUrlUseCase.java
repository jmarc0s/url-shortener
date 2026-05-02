package br.com.jmarcos.url_shortener.application.usecase.url;

import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;

public class RedirectUrlUseCase {
    private final UrlRepository urlRepository;

    public RedirectUrlUseCase(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public Url execute(String shortCode) {
        return urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found"));
    }
}
