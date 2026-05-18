package br.com.jmarcos.url_shortener.application.usecase.url;

import br.com.jmarcos.url_shortener.application.exceptions.ResourceNotFoundException;
import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;

public class SetActiveUrlStatusUseCase {
    private final UrlRepository urlRepository;

    public SetActiveUrlStatusUseCase(UrlRepository urlRepository){
        this.urlRepository = urlRepository;
    }

    public void execute(Long id, Boolean isActive) {
        Url url = this.getUrlOrThrow(id);
        url.setIsActive(isActive);

        urlRepository.save(url);
    }


    private Url getUrlOrThrow(Long id) {
        return this.urlRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Not found"));
    }
}
