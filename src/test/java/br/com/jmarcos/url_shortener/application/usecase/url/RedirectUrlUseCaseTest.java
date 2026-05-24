package br.com.jmarcos.url_shortener.application.usecase.url;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.url_shortener.application.click.ClickTrackingGateway;
import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Click;
import br.com.jmarcos.url_shortener.domain.Url;
import br.com.jmarcos.url_shortener.infrastructure.cache.UrlCacheGateway;

@ExtendWith(MockitoExtension.class)
public class RedirectUrlUseCaseTest {
    @InjectMocks
    private RedirectUrlUseCase redirectUrlUseCase;

    @Mock
    private UrlRepository urlRepository;

    @Mock
    private ClickTrackingGateway clickTrackingGateway;

    @Mock
    private UrlCacheGateway urlCacheGateway;

    @Test
    void shouldReturnUrlFromCacheWhenFoundInCache() {
        String shortCode = "abc123";
        String expectedResult = "https://google.com";

        when(this.urlCacheGateway.get(anyString())).thenReturn(Optional.of("https://google.com"));

        Url result = this.redirectUrlUseCase.execute(
                shortCode,
                "127.0.0.1",
                "Chrome"
        );
        assertEquals(expectedResult, result.getOriginalUrl());

        verify(this.urlCacheGateway, times(1)).get(anyString());
        verify(this.urlRepository, never()).findByShortCode(anyString());
        verify(this.clickTrackingGateway, never()).track(any(Click.class));
        verify(this.urlCacheGateway, never()).save(anyString(), anyString());
    }

    @Test
    void shouldReturnUrlFromDatabaseWhenNotFoundInCacheButFoundInDatabase() {
        String shortCode = "abc123";
        String expectedResult = "https://google.com";

        when(this.urlCacheGateway.get(anyString())).thenReturn(Optional.empty());
        when(this.urlRepository.findByShortCode(anyString())).thenReturn(Optional.of(new Url(
                null,
                expectedResult,
                shortCode,
                null,
                true
        )));

        Url result = this.redirectUrlUseCase.execute(
                shortCode,
                "127.0.0.1",
                "Chrome"
        );
        assertEquals(expectedResult, result.getOriginalUrl());

        verify(this.urlCacheGateway, times(1)).get(anyString());
        verify(this.urlRepository, times(1)).findByShortCode(anyString());
        verify(this.clickTrackingGateway, times(1)).track(any(Click.class));
        verify(this.urlCacheGateway, times(1)).save(anyString(), anyString());
    }

    @Test
    void shouldThrowExceptionWhenNotFoundInCacheAndNotFoundInDatabase() {
        String shortCode = "abc123";

        when(this.urlCacheGateway.get(anyString())).thenReturn(Optional.empty());
        when(this.urlRepository.findByShortCode(anyString())).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> this.redirectUrlUseCase.execute(
                shortCode,
                "127.0.0.1",
                "Chrome"
        ));

        verify(this.urlCacheGateway, times(1)).get(anyString());
        verify(this.urlRepository, times(1)).findByShortCode(anyString());
        verify(this.clickTrackingGateway, never()).track(any(Click.class));
        verify(this.urlCacheGateway, never()).save(anyString(), anyString());
    }

}
