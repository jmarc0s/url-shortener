package br.com.jmarcos.url_shortener.application.usecase.url;

import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;

public class SetActiveUrlStatusUseCase {
    private final UrlRepository urlRepository;

    public SetActiveUrlStatusUseCase(UrlRepository urlRepository){
        this.urlRepository = urlRepository;
    }

    public void execute(Long id, Boolean isActive) {
        Url savedUrl = this.getUrlOrThrow(id);
        savedUrl.setIsActive(isActive);

        urlRepository.save(savedUrl);
    }


    private Url getUrlOrThrow(Long id) {
        return this.urlRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));
    }
}
