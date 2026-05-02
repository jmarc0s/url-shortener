package br.com.jmarcos.url_shortener.infrastructure.persistence.jpa_repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.jmarcos.url_shortener.infrastructure.persistence.entity.UrlEntity;

public interface JpaUrlRepository extends JpaRepository<UrlEntity, Long> {

    Optional<UrlEntity> findByShortCode(String shortCode);
}
