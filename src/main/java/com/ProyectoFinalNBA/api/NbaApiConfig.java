package com.ProyectoFinalNBA.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class NbaApiConfig {

        @Bean
        public WebClient webClient() {
            return WebClient.builder()
                    .baseUrl("https://api-nba-v1.p.rapidapi.com")
                    .defaultHeader("X-RapidAPI-Key", "0752fba05cb03d72acc3c3b12673d037")
                    .defaultHeader("X-RapidAPI-Host", "api-nba-v1.p.rapidapi.com")
                    .build();
        }
    }

