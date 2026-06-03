package upiicsa.dev.serviciooptometria.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.serviciooptometria.dto.EspecificacionesLentesRequestDTO;
import upiicsa.dev.serviciooptometria.service.OptometristaLentesService;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/optometrista/lentes")
public class OptometristaLentesController {

    private final OptometristaLentesService lentesService;

    public OptometristaLentesController(OptometristaLentesService lentesService) {
        this.lentesService = lentesService;
    }

    @PostMapping("/especificaciones")
    public ResponseEntity<?> registrarEspecificacionesLentes(
            @RequestBody EspecificacionesLentesRequestDTO request,
            @RequestHeader(value = "X-Username", required = false) String xUsername
    ) {

        String username = xUsername != null ? xUsername : "opto.carmen";

        Integer idExamen = lentesService.registrarEspecificacionesLentes(
                request,
                username
        );

        return ResponseEntity.ok(
                Map.of(
                        "mensaje", "Especificaciones de lentes registradas correctamente",
                        "idExamen", idExamen,
                        "idAsignacion", request.getIdAsignacion()
                )
        );
    }
}