package com.morotech.bookreview.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    /**
     * Creates a reusable RestClient bean for external HTTP calls.
     */
    @Bean
    public RestClient restClient() {
        return RestClient.builder().build();
    }
}
