package com.ProyectoFinalNBA.repository;

import com.ProyectoFinalNBA.modelo.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    List<Jugador> findByEquipoId(Long equipoId);
    List<Jugador> findByEdad(int edad);
    List<Jugador> findByAltura(double altura);
    List<Jugador> findByPosicion(String posicion);

    List<Jugador> findByNombreContaining(String nombre);


}
