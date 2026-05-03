package br.com.jmarcos.url_shortener.infrastructure.persistence.jpa_repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.jmarcos.url_shortener.infrastructure.persistence.entity.ClickEntity;

public interface JpaClickRepository extends JpaRepository<ClickEntity, Long>{
    
}
