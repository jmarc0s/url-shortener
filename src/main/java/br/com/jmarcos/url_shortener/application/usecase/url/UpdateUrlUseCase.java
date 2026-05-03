package br.com.jmarcos.url_shortener.application.usecase.url;

import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;

public class UpdateUrlUseCase {
    private final UrlRepository urlRepository;
    
    public UpdateUrlUseCase(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public Url execute(Long id,String originalUrl) {
        Url url = this.getUrlOrThrow(id);

        url.setOriginalUrl(originalUrl);

        return urlRepository.save(url);
    }

    private Url getUrlOrThrow(Long id) {
        return this.urlRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));
    }
}
