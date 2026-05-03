package br.com.jmarcos.url_shortener.application.click;

import br.com.jmarcos.url_shortener.domain.Click;

public interface ClickTrackingGateway {
    void track(Click click);
}