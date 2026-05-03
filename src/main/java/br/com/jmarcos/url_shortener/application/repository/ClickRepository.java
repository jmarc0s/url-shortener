package br.com.jmarcos.url_shortener.application.repository;

import java.util.Optional;

import br.com.jmarcos.url_shortener.domain.Click;

public interface ClickRepository {
    Click save(Click click);

    Optional<Click> findById(Long id);
}
