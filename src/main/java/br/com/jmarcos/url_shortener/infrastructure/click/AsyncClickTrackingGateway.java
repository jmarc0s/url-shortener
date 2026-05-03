package br.com.jmarcos.url_shortener.infrastructure.click;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import br.com.jmarcos.url_shortener.application.click.ClickTrackingGateway;
import br.com.jmarcos.url_shortener.application.repository.ClickRepository;
import br.com.jmarcos.url_shortener.domain.Click;

@Service
public class AsyncClickTrackingGateway implements ClickTrackingGateway {

    private final ClickRepository clickRepository;

    public AsyncClickTrackingGateway(
        ClickRepository clickRepository
    ) {
        this.clickRepository = clickRepository;
    }

    @Async
    @Override
    public void track(Click click) {
        clickRepository.save(click);
    }
}
