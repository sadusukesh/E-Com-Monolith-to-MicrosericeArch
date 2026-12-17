package com.cartservice.cartservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
public class ProductClientConfig {
    @Bean
    public RestClient productRestClient(@org.springframework.beans.factory.annotation.Value("${product.service.url}") String baseUrl,
                                        @org.springframework.beans.factory.annotation.Value("${product.service.connect-timeout:2s}") Duration connectTimeout,
                                        @Value("${product.service.read-timeout:5s}") Duration readTimeout
    ) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(connectTimeout);
        requestFactory.setReadTimeout(readTimeout);

        return RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(requestFactory)
                .build();
    }


}

