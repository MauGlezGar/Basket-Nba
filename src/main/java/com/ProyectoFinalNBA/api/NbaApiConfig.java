package com.ProyectoFinalNBA.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class NbaApiConfig {

    @Bean
    public WebClient webClient(@Value("${nba.api.key}") String apiKey) {
        return WebClient.builder()
                .baseUrl("https://api-nba-v1.p.rapidapi.com")
                .defaultHeader("X-RapidAPI-Key", apiKey)
                .defaultHeader("X-RapidAPI-Host", "api-nba-v1.p.rapidapi.com")
                .build();
    }
    }

