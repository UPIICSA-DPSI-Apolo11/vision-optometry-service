package upiicsa.dev.serviciooptometria.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.serviciooptometria.dto.limbo.*;
import upiicsa.dev.serviciooptometria.service.OptometryLimboService;

@RestController
@RequestMapping("/limbo")
public class OptometryLimboController {

    private final OptometryLimboService limboService;

    public OptometryLimboController(OptometryLimboService limboService) {
        this.limboService = limboService;
    }

    @GetMapping("/optometristas-disponibles")
    public ResponseEntity<OptometristasDisponiblesResponseDTO> listarOptometristasDisponibles() {
        return ResponseEntity.ok(limboService.listarOptometristasDisponibles());
    }

    @PostMapping("/asignar-optometrista")
    public ResponseEntity<AsignarOptometristaResponseDTO> asignarOptometrista(
            @RequestBody AsignarOptometristaRequestDTO request
    ) {
        return ResponseEntity.ok(limboService.asignarOptometrista(request));
    }

    @PostMapping("/actualizar-estado-optometrista")
    public ResponseEntity<ActualizarEstadoResponseDTO> actualizarEstadoOptometrista(
            @RequestBody ActualizarEstadoOptometristaRequestDTO request
    ) {
        return ResponseEntity.ok(limboService.actualizarEstadoOptometrista(request));
    }

    @GetMapping("/examen-especificaciones/{idExamen}")
    public ResponseEntity<ExamenEspecificacionesResponseDTO> obtenerEspecificacionesExamen(
            @PathVariable Integer idExamen
    ) {
        return ResponseEntity.ok(limboService.obtenerEspecificacionesExamen(idExamen));
    }
}
