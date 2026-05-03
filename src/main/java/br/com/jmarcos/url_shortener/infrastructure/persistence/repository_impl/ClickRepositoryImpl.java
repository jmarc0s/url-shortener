package br.com.jmarcos.url_shortener.infrastructure.persistence.repository_impl;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import br.com.jmarcos.url_shortener.application.repository.ClickRepository;
import br.com.jmarcos.url_shortener.domain.Click;
import br.com.jmarcos.url_shortener.infrastructure.persistence.entity.ClickEntity;
import br.com.jmarcos.url_shortener.infrastructure.persistence.jpa_repository.JpaClickRepository;
import br.com.jmarcos.url_shortener.infrastructure.persistence.mapper.ClickMapper;

@Repository
public class ClickRepositoryImpl implements ClickRepository {

    private final JpaClickRepository jpaRepository;

    public ClickRepositoryImpl(JpaClickRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Click save(Click click) {
        ClickEntity entity = ClickMapper.toEntity(click);
        ClickEntity saved = jpaRepository.save(entity);
        return ClickMapper.toDomain(saved);
    }

    @Override
    public Optional<Click> findById(Long id) {
        return jpaRepository.findById(id)
            .map(ClickMapper::toDomain);
    }
    
}
