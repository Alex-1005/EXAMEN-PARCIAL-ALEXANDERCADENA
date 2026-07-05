package com.restaurantetech.svcorders.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${svc-menu.base-url}")
    private String svcMenuBaseUrl;

    @Bean
    public WebClient menuWebClient() {
        return WebClient.builder()
                .baseUrl(svcMenuBaseUrl)
                .build();
    }
}
