package br.com.jmarcos.url_shortener.application.repository;

import java.util.Optional;

import br.com.jmarcos.url_shortener.domain.Url;

public interface UrlRepository {
    Url save(Url url);

    Optional<Url> findByShortCode(String shortCode);

    Optional<Url> findById(Long id);
}
