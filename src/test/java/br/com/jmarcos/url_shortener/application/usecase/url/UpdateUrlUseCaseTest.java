package br.com.jmarcos.url_shortener.application.usecase.url;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;
import br.com.jmarcos.url_shortener.infrastructure.cache.UrlCacheGateway;

@ExtendWith(MockitoExtension.class)
public class UpdateUrlUseCaseTest {
    @InjectMocks
    private UpdateUrlUseCase updateUrlUseCase;

    @Mock
    private UrlRepository urlRepository;

    @Mock
    private UrlCacheGateway urlCacheGateway;

    @Test
    void shouldReturnUpdatedUrlWhenSuccessful() {
        Url expectedUrl = createUrl();
        Url oldUrl = createUrl();
        oldUrl.setOriginalUrl("https://github.com");
        when(this.urlRepository.findById(anyLong())).thenReturn(Optional.of(oldUrl));
        when(this.urlRepository.save(any(Url.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Url returnedUrl = this.updateUrlUseCase.execute(expectedUrl.getId(), expectedUrl.getOriginalUrl());

        assertNotNull(returnedUrl);
        assertEquals(expectedUrl.getId(), returnedUrl.getId());
        assertEquals(expectedUrl.getOriginalUrl(), returnedUrl.getOriginalUrl());
        assertEquals(expectedUrl.getShortCode(), returnedUrl.getShortCode());
        assertEquals(expectedUrl.getCreatedAt(), returnedUrl.getCreatedAt());
        assertEquals(expectedUrl.getIsActive(), returnedUrl.getIsActive());

        verify(this.urlRepository, times(1)).findById(anyLong());
        verify(this.urlRepository, times(1)).save(any(Url.class));
        verify(this.urlCacheGateway, times(1)).delete(anyString());
    }

    @Test
    void shouldThrowExceptionWhenUrlNotFound() {
        when(this.urlRepository.findById(anyLong())).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> this.updateUrlUseCase.execute(2L, "https://github.com/jmarc0s"));

        verify(this.urlRepository, times(1)).findById(anyLong());
        verify(this.urlRepository, never()).save(any(Url.class));
        verify(this.urlCacheGateway, never()).delete(anyString());
    }

    private Url createUrl() {
        return new Url(
                1L,
                "https://github.com/jmarc0s",
                "abc123",
                LocalDateTime.of(2026, 5, 23, 10, 30),
                true
        );
    }
}
