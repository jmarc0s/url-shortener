package br.com.jmarcos.url_shortener.application.usecase.url;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;

@ExtendWith(MockitoExtension.class)
public class SetActiveUrlStatusUseCaseTest {

    @InjectMocks
    private SetActiveUrlStatusUseCase setActiveUrlStatusUseCase;

    @Mock
    private UrlRepository urlRepository;

    @ParameterizedTest
    @ValueSource(booleans = {true, false})
    void shouldNotReturnAnythingWhenSuccessful(boolean isActive) {
        when(this.urlRepository.findById(anyLong())).thenReturn(Optional.of(new Url()));

        this.setActiveUrlStatusUseCase.execute(1L, isActive);

        verify(this.urlRepository, times(1)).findById(anyLong());
        verify(this.urlRepository, times(1)).save(any(Url.class));
    }

    @Test
    void shouldThrowExceptionWhenUrlNotFound() {
        when(this.urlRepository.findById(anyLong())).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> this.setActiveUrlStatusUseCase.execute(2L, true));

        verify(this.urlRepository, times(1)).findById(anyLong());
        verify(this.urlRepository, never()).save(any(Url.class));
    }
}
