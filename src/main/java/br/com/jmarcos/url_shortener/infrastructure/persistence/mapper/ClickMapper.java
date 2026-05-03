package br.com.jmarcos.url_shortener.infrastructure.persistence.mapper;

import br.com.jmarcos.url_shortener.domain.Click;
import br.com.jmarcos.url_shortener.infrastructure.persistence.entity.ClickEntity;

public class ClickMapper {
    public static Click toDomain(ClickEntity entity) {
        return new Click(
            entity.getId(),
            UrlMapper.toDomain(entity.getUrl()),
            entity.getAccessedAt(),
            entity.getIpAddress(),
            entity.getUserAgent()
        );
    }

    public static ClickEntity toEntity(Click domain) {
        return ClickEntity
            .builder()
            .id(domain.getId())
            .url(UrlMapper.toEntity(domain.getUrl()))
            .accessedAt(domain.getAccessedAt())
            .ipAddress(domain.getIpAddress())
            .userAgent(domain.getUserAgent())
            .build();
    }
}
