package com.ProyectoFinalNBA.repository;

import com.ProyectoFinalNBA.modelo.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository

public interface PartidoRepository extends JpaRepository<Partido, Long> {

    List<Partido> findByFecha(Date fecha);
    Optional <Partido> findById(Long id);

}
