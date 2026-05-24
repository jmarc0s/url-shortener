package br.com.jmarcos.url_shortener.application.usecase.url;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;

@ExtendWith(MockitoExtension.class)
public class ShortenUrlUseCaseTest {
    @InjectMocks
    private ShortenUrlUseCase shortenUrlUseCase;

    @Mock
    private UrlRepository urlRepository;

    @Test
    void shouldShortenUrlSuccessfully() {
        Url expectedUrl = createUrl();
        when(this.urlRepository.save(any(Url.class))).thenAnswer(invocation -> {
            Url url = (Url) invocation.getArgument(0);
            url.setId(1L);
            return url;
        }).thenAnswer(invocation -> invocation.getArgument(0));

        Url returnedUrl = this.shortenUrlUseCase.execute(expectedUrl.getOriginalUrl());

        assertNotNull(returnedUrl);
        assertNotNull(returnedUrl.getId());
        assertEquals(expectedUrl.getOriginalUrl(), returnedUrl.getOriginalUrl());
        assertNotNull(returnedUrl.getShortCode());
        assertNotNull(returnedUrl.getCreatedAt());
        assertEquals(expectedUrl.getIsActive(), returnedUrl.getIsActive());

        verify(this.urlRepository, times(2)).save(any(Url.class));
        verifyNoMoreInteractions((this.urlRepository));
    }
    private Url createUrl() {
        return new Url(
                null,
                "https://github.com/jmarc0s",
                null,
                LocalDateTime.of(2026, 5, 23, 10, 30),
                true
        );
    }
}
