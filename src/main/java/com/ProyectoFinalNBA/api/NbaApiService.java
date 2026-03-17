package com.ProyectoFinalNBA.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class NbaApiService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public NbaApiService(WebClient webClient) {
        this.webClient = webClient;
        this.objectMapper = new ObjectMapper();
    }

    public List<TeamDTO> getTeams() {
        try {
            String json = webClient.get()
                    .uri("/teams")
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            TeamResponseDTO response = objectMapper.readValue(json, TeamResponseDTO.class);

            return response.getResponse();

        } catch (Exception e) {
            throw new RuntimeException("Error al obtener equipos", e);
        }
    }
    public String getTeamsRaw() {
        try {
            return webClient.get()
                    .uri("/teams")
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (Exception e) {
            e.printStackTrace();
            return "ERROR: " + e.getMessage();
        }
    }

}
