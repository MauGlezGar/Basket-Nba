package com.ProyectoFinalNBA.servicio;

import com.ProyectoFinalNBA.modelo.Equipo;
import com.ProyectoFinalNBA.modelo.Jugador;
import com.ProyectoFinalNBA.modelo.Posicion;
import com.ProyectoFinalNBA.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JugadorService {

    private final JugadorRepository jugadorRepository;

    public JugadorService(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    // Otros métodos del servicio...
    public List<Jugador> listarJugadores(){
        return jugadorRepository.findAll();
    }

    public Optional<Jugador> buscarPorId(Long id){

        return jugadorRepository.findById(id);
    }

    public Jugador crearJugador(Jugador jugador){
        return jugadorRepository.save(jugador);
    }

    public List<Jugador> buscarPorEquipo(Equipo equipo){
        return jugadorRepository.findByEquipoId(equipo.getId());

    }

    public List<Jugador> buscarPorEdad(Jugador jugador){
        return jugadorRepository.findByEdad(jugador.getEdad());

    }

    public List<Jugador> buscarPorId(Jugador jugador){
        return jugadorRepository.findByNombreContaining(jugador.getNombre());

    }

    public List<Jugador> buscarPorAltura(Jugador jugador){
        return jugadorRepository.findByAltura(jugador.getAltura());

    }

    public List<Jugador> buscarPorPosicion(Posicion posicion){
        return jugadorRepository.findByPosicion(posicion.toString());

    }

    public Jugador actualizar(Long id, Jugador jugadorActualizado) {

        Jugador jugador = jugadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        jugador.setNombre(jugadorActualizado.getNombre());
        jugador.setEdad(jugadorActualizado.getEdad());
        jugador.setEquipo(jugadorActualizado.getEquipo());

        return jugadorRepository.save(jugador);
    }

}
