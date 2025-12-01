package com.sarf.ms_analise.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class HttpClientConfig {

    //comunicação HTTP síncrona entre os microserviços (ms-analise chamando ms-reputacao/ms-notificacao, se necessário).
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}