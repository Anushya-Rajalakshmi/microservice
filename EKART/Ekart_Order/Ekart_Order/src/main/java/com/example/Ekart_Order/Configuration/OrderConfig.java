package com.example.Ekart_Order.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class OrderConfig {

    @Bean
    public WebClient webClient(WebClient.Builder builder){
        return builder.build();
    }
}
