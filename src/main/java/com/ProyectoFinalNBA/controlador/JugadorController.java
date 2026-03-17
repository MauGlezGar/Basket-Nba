package com.ProyectoFinalNBA.controlador;

import com.ProyectoFinalNBA.modelo.Equipo;
import com.ProyectoFinalNBA.modelo.Jugador;
import com.ProyectoFinalNBA.modelo.Pabellon;
import com.ProyectoFinalNBA.servicio.EquipoService;
import com.ProyectoFinalNBA.servicio.JugadorService;
import com.ProyectoFinalNBA.servicio.PabellonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {

    private final JugadorService jugadorService;
    private final EquipoService equipoService;
    private final PabellonService pabellonService;

    public JugadorController(JugadorService jugadorService, EquipoService equipoService, PabellonService pabellonService) {
        this.jugadorService = jugadorService;
        this.equipoService = equipoService;
        this.pabellonService = pabellonService;
    }

    @GetMapping
    public List<Jugador> listarTodos() {
        return jugadorService.listarJugadores();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jugador> buscarPorId(@PathVariable Long id) {
        return jugadorService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());

    }

    @GetMapping("/equipo/{equipo}")
    public List<Jugador> buscarPorEquipo(@PathVariable Equipo equipo) {
        return jugadorService.buscarPorEquipo(equipo);
    }

    @GetMapping("/pabellon/{pabellon}")
    public List<Pabellon> buscarPorCapacidad(@PathVariable Pabellon pabellon) {
        return pabellonService.buscarPorCapacidad(pabellon);
    }
    @GetMapping("/equipo/{equipo}/pabellon")
    public List<Pabellon> buscarPabellonPorEquipo(@PathVariable Equipo equipo) {
        return pabellonService.buscarPabellonPorEquipo(equipo);
    }


    @PostMapping
    public ResponseEntity<Jugador> crear(@Valid @RequestBody Jugador jugador) {
        Jugador nuevo = jugadorService.crearJugador(jugador);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }
    @PostMapping("/equipo")
    public ResponseEntity<Equipo> crear(@Valid @RequestBody Equipo equipo) {
        Equipo nuevo = equipoService.crearEquipo(equipo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }
    @PostMapping("/pabellon")
    public ResponseEntity<Pabellon> crear(@Valid @RequestBody Pabellon pabellon) {
        Pabellon nuevo = pabellonService.crearPabellon(pabellon);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }



    @PutMapping("/{id}")
    public ResponseEntity<Jugador> actualizar(
            @PathVariable Long id, @Valid @RequestBody Jugador jugador) {
        try {
            Jugador actualizado = jugadorService.actualizar(id, jugador);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
