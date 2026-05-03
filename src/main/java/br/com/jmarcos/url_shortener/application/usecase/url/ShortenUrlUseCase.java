package br.com.jmarcos.url_shortener.application.usecase.url;

import java.time.LocalDateTime;

import br.com.jmarcos.url_shortener.application.repository.UrlRepository;
import br.com.jmarcos.url_shortener.domain.Url;

public class ShortenUrlUseCase {
    private final UrlRepository urlRepository;
    private static final String BASE62 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public ShortenUrlUseCase(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public Url execute(String originalUrl) {

        Url url = new Url(
                null,
                originalUrl,
                null,
                LocalDateTime.now(),
                true
        );

        Url savedUrl = urlRepository.save(url);
        savedUrl.setShortCode(encode(savedUrl.getId()));

        return urlRepository.save(savedUrl);
    }

    private String encode(long value) {
        StringBuilder sb = new StringBuilder();

        while (value > 0) {
            int remainder = (int) (value % 62);
            sb.append(BASE62.charAt(remainder));
            value /= 62;
        }

        return sb.reverse().toString();
    }
}
