package br.com.jmarcos.url_shortener.infrastructure.persistence.repository_impl;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;
import br.com.jmarcos.url_shortener.infrastructure.persistence.entity.UrlEntity;
import br.com.jmarcos.url_shortener.infrastructure.persistence.jpa_repository.JpaUrlRepository;
import br.com.jmarcos.url_shortener.infrastructure.persistence.mapper.UrlMapper;

@Repository
public class UrlRepositoryImpl implements UrlRepository {

    private final JpaUrlRepository jpaRepository;

    public UrlRepositoryImpl(JpaUrlRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Url save(Url url) {
        UrlEntity entity = UrlMapper.toEntity(url);
        UrlEntity saved = jpaRepository.save(entity);
        return UrlMapper.toDomain(saved);
    }

    @Override
    public Optional<Url> findByShortCode(String shortCode) {
        return jpaRepository.findByShortCode(shortCode)
                .map(UrlMapper::toDomain);
    }

    @Override
    public Optional<Url> findById(Long id) {
        return jpaRepository.findById(id)
            .map(UrlMapper::toDomain);
    }
    
}
