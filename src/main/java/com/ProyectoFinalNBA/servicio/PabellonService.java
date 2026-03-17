package com.ProyectoFinalNBA.servicio;


import com.ProyectoFinalNBA.modelo.Equipo;
import com.ProyectoFinalNBA.modelo.Pabellon;
import com.ProyectoFinalNBA.repository.PabellonRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PabellonService {
    private final PabellonRepository pabellonRepository;

    public PabellonService(PabellonRepository pabellonRepository) {
        this.pabellonRepository = pabellonRepository;
    }

    // Otros métodos del servicio...
    public List<Pabellon> listarPabellonesCiudad(String ciudad){
        return pabellonRepository.findByCiudad(ciudad);
    }

    public Optional<Pabellon> buscarPorId(Long id){

        return pabellonRepository.findById(id);
    }

    public Pabellon crearPabellon(Pabellon pabellon){
        return pabellonRepository.save(pabellon);
    }

    public List<Pabellon> buscarPabellonPorEquipo(Equipo equipo) {
        return pabellonRepository.findByEquipoId(equipo.getId());
    }

    public List<Pabellon> buscarPorCapacidad(Pabellon pabellon){
        return pabellonRepository.findByCapacidad(pabellon.getCapacidad());

    }

    public List<Pabellon> buscarPorNombre(Pabellon pabellon){
        return pabellonRepository.findByNombreContainingIgnoreCase(pabellon.getNombre());
    }

    public Pabellon actualizar(Long id, Pabellon pabellonActualizado) {

        Pabellon pabellon = pabellonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pabellon no encontrado"));

        pabellon.setNombre(pabellonActualizado.getNombre());
        pabellon.setCiudad(pabellonActualizado.getCiudad());
        pabellon.setCapacidad(pabellonActualizado.getCapacidad());

        return pabellonRepository.save(pabellon);
    }
}
