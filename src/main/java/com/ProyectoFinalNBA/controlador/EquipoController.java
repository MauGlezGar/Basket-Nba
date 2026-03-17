package com.ProyectoFinalNBA.controlador;

import com.ProyectoFinalNBA.api.NbaApiService;
import com.ProyectoFinalNBA.servicio.EquipoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/equipos")

    public class EquipoController {

        private final EquipoService equipoService;
        private final NbaApiService nbaApiService;

    public EquipoController(EquipoService equipoService, NbaApiService nbaApiService) {
            this.equipoService = equipoService;
        this.nbaApiService = nbaApiService;
    }

        @PostMapping("/importar")
        public String importarEquipos() {
            equipoService.importarEquiposDesdeApi();
            return "Equipos importados correctamente";
        }

    // 👇 NUEVO endpoint de prueba
    @GetMapping("/test-api")
    public String testApi() {
        return nbaApiService.getTeamsRaw();
    }

}

