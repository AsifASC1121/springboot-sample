package com.magento.demo.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class MagentoConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Value("${magento.base.url}")
    private String baseUrl;

    @Value("${magento.token}")
    private String token;

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getToken() {
        return token;
    }
}

