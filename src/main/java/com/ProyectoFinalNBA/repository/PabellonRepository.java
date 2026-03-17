package com.ProyectoFinalNBA.repository;

import com.ProyectoFinalNBA.modelo.Pabellon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PabellonRepository extends JpaRepository<Pabellon, Long> {

    List<Pabellon> findByNombreContainingIgnoreCase(String nombre);

    List<Pabellon> findByCapacidad(int capacidad);

    Optional<Pabellon> findById(Long id);

    List<Pabellon> findByCiudad(String ciudad);

    List<Pabellon> findByEquipoId(Long equipoId);

}
