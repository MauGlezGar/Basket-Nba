package com.ProyectoFinalNBA.repository;

import com.ProyectoFinalNBA.modelo.Colores;
import com.ProyectoFinalNBA.modelo.Equipo;
import com.ProyectoFinalNBA.modelo.Pabellon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface EquipoRepository extends JpaRepository<Equipo, Long> {

    List<Equipo> findByPabellon(Pabellon pabellon);
    List<Equipo> findByNombreContainingIgnoreCase(String nombre);
    List<Equipo> findByColores(Colores colores);


}
