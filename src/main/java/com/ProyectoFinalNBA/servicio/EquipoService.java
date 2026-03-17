package com.ProyectoFinalNBA.servicio;

import com.ProyectoFinalNBA.api.NbaApiService;
import com.ProyectoFinalNBA.api.TeamDTO;
import com.ProyectoFinalNBA.mapper.TeamMapper;
import com.ProyectoFinalNBA.modelo.Colores;
import com.ProyectoFinalNBA.modelo.Equipo;
import com.ProyectoFinalNBA.modelo.Pabellon;
import com.ProyectoFinalNBA.repository.EquipoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipoService {

    private final EquipoRepository equipoRepository;
    private final NbaApiService nbaApiService;
    private final TeamMapper teamMapper;

    public EquipoService(EquipoRepository equipoRepository, NbaApiService nbaApiService, TeamMapper teamMapper) {
        this.equipoRepository = equipoRepository;
        this.nbaApiService = nbaApiService;
        this.teamMapper = teamMapper;
    }

    // Otros métodos del servicio...
    public List<Equipo> listarEquiposColores(Colores colores){
        return equipoRepository.findByColores(colores);
    }

    public Optional<Equipo> buscarPorId(Long id){

        return equipoRepository.findById(id);
    }

    public Equipo crearEquipo(Equipo equipo){
        return equipoRepository.save(equipo);
    }

    public List<Equipo> buscarPorPabellon(Pabellon pabellon) {
        return equipoRepository.findByPabellon(pabellon);
    }
    public List<Equipo> buscarPorNombre(Equipo equipo){
        return equipoRepository.findByNombreContainingIgnoreCase(equipo.getNombre());

    }

    public Equipo actualizar(Long id, Equipo equipoActualizado) {

        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        equipo.setNombre(equipoActualizado.getNombre());
        equipo.setConferencia(equipoActualizado.getConferencia());
        equipo.setPabellon(equipoActualizado.getPabellon());

        return equipoRepository.save(equipo);
    }
    public void importarEquiposDesdeApi() {
        List<TeamDTO> teams = nbaApiService.getTeams();

        for (TeamDTO dto : teams) {
            Equipo equipo = teamMapper.toEntity(dto);
            equipoRepository.save(equipo);
        }
    }
}
