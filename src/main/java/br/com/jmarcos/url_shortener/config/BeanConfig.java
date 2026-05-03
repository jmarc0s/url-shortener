package br.com.jmarcos.url_shortener.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.application.usecase.url.RedirectUrlUseCase;
import br.com.jmarcos.url_shortener.application.usecase.url.SetActiveUrlStatusUseCase;
import br.com.jmarcos.url_shortener.application.usecase.url.ShortenUrlUseCase;

@Configuration
public class BeanConfig {
    @Bean
    public ShortenUrlUseCase shortenUrlUseCase(UrlRepository repo) {
        return new ShortenUrlUseCase(repo);
    }

    @Bean
    public RedirectUrlUseCase redirectUrlUseCase(UrlRepository repo) {
        return new RedirectUrlUseCase(repo);
    }

    @Bean
    public SetActiveUrlStatusUseCase setActiveUrlStatusUseCase(UrlRepository repo) {
        return new SetActiveUrlStatusUseCase(repo);
    }
}
