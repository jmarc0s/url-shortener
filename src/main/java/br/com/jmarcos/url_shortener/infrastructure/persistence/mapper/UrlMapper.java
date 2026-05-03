package br.com.jmarcos.url_shortener.infrastructure.persistence.mapper;

import br.com.jmarcos.url_shortener.domain.Url;
import br.com.jmarcos.url_shortener.infrastructure.persistence.entity.UrlEntity;

public class UrlMapper {

    public static Url toDomain(UrlEntity entity) {
        return new Url(
            entity.getId(),
            entity.getOriginalUrl(),
            entity.getShortCode(),
            entity.getCreatedAt(),
            entity.getIsActive()
        );
    }

    public static UrlEntity toEntity(Url domain) {
        return UrlEntity
            .builder()
            .id(domain.getId())
            .originalUrl(domain.getOriginalUrl())
            .shortCode(domain.getShortCode())
            .createdAt(domain.getCreatedAt())
            .isActive(domain.getIsActive())
            .build();
    }
}