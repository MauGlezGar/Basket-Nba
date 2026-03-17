package com.ProyectoFinalNBA.api;

import java.util.List;

public class TeamResponseDTO {

    private List<TeamDTO> response;


    public List<TeamDTO> getResponse() {
        return response;
    }

    public void setResponse(List<TeamDTO> response) {
        this.response = response;
    }
}
