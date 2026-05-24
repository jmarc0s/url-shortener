package br.com.jmarcos.url_shortener.application.usecase.url;

import br.com.jmarcos.url_shortener.application.exceptions.ResourceNotFoundException;
import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;
import br.com.jmarcos.url_shortener.infrastructure.cache.UrlCacheGateway;

public class UpdateUrlUseCase {
    private final UrlRepository urlRepository;
    private final UrlCacheGateway urlCacheGateway;
    
    public UpdateUrlUseCase(UrlRepository urlRepository, UrlCacheGateway urlCacheGateway) {
        this.urlRepository = urlRepository;
        this.urlCacheGateway = urlCacheGateway;
    }

    public Url execute(Long id, String originalUrl) {
        Url url = this.getUrlOrThrow(id);

        url.setOriginalUrl(originalUrl);

        this.urlCacheGateway.delete(url.getShortCode());

        return urlRepository.save(url);
    }

    private Url getUrlOrThrow(Long id) {
        return this.urlRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("URL not found"));
    }
}
