package com.ProyectoFinalNBA.servicio;

import com.ProyectoFinalNBA.modelo.Partido;
import com.ProyectoFinalNBA.repository.PartidoRepository;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class PartidoService {

    private final PartidoRepository partidoRepository;

    public PartidoService(PartidoRepository partidoRepository) {
        this.partidoRepository = partidoRepository;
    }

    public java.util.List<Partido> listarTodos() {
        return partidoRepository.findAll();
    }

    public java.util.Optional<Partido> buscarPorId(Long id) {
        return partidoRepository.findById(id);
    }

    public Partido guardar(Partido partido) {
        return partidoRepository.save(partido);
    }

    public java.util.List<Partido> buscarPorFecha(Date fecha) {
        return partidoRepository.findByFecha(fecha);
    }

    public Partido actualizar(Long id, Partido partidoActualizado) {
        return partidoRepository.findById(id).map(partido -> {
            partido.setEquipoLocal(partidoActualizado.getEquipoLocal());
            partido.setEquipoVisitante(partidoActualizado.getEquipoVisitante());
            partido.setPuntosLocal(partidoActualizado.getPuntosLocal());
            partido.setPuntosVisitante(partidoActualizado.getPuntosVisitante());
            partido.setFecha(partidoActualizado.getFecha());
            return partidoRepository.save(partido);
        }).orElseThrow(() -> new RuntimeException("Partido no encontrado"));
    }

    public void eliminar(Long id) {
        partidoRepository.deleteById(id);
    }

}
