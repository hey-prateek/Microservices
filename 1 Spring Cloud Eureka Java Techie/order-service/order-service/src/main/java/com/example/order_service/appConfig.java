package com.example.order_service;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;


@Configuration
public class appConfig {

    @Bean
    @LoadBalanced        // IMPORTANT for Eureka
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}