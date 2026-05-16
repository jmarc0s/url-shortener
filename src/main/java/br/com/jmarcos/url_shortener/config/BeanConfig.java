package br.com.jmarcos.url_shortener.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.jmarcos.url_shortener.application.click.ClickTrackingGateway;
import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.application.usecase.url.RedirectUrlUseCase;
import br.com.jmarcos.url_shortener.application.usecase.url.SetActiveUrlStatusUseCase;
import br.com.jmarcos.url_shortener.application.usecase.url.ShortenUrlUseCase;
import br.com.jmarcos.url_shortener.application.usecase.url.UpdateUrlUseCase;
import br.com.jmarcos.url_shortener.infrastructure.cache.UrlCacheGateway;

@Configuration
public class BeanConfig {
    @Bean
    public ShortenUrlUseCase shortenUrlUseCase(UrlRepository repo) {
        return new ShortenUrlUseCase(repo);
    }

    @Bean
    public RedirectUrlUseCase redirectUrlUseCase(UrlRepository repo, ClickTrackingGateway clickTrackingGateway, UrlCacheGateway urlCacheGateway) {
        return new RedirectUrlUseCase(repo, clickTrackingGateway, urlCacheGateway);
    }

    @Bean
    public SetActiveUrlStatusUseCase setActiveUrlStatusUseCase(UrlRepository repo) {
        return new SetActiveUrlStatusUseCase(repo);
    }

    @Bean
    public UpdateUrlUseCase updateUrlUseCase(UrlRepository repo, UrlCacheGateway urlCacheGateway) {
        return new UpdateUrlUseCase(repo, urlCacheGateway);
    }
}
