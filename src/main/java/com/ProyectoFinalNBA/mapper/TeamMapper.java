package com.ProyectoFinalNBA.mapper;

import com.ProyectoFinalNBA.api.TeamDTO;
import com.ProyectoFinalNBA.modelo.Equipo;
import org.springframework.stereotype.Component;

@Component
public class TeamMapper {

        public Equipo toEntity(TeamDTO dto) {
            Equipo equipo = new Equipo();
            equipo.setNombre(dto.getName());
            equipo.setConferencia("NBA"); // temporal
            return equipo;
        }

}

