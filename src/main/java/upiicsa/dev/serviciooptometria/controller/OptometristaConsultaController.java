package upiicsa.dev.serviciooptometria.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.serviciooptometria.dto.ExamenRequestDTO;
import upiicsa.dev.serviciooptometria.service.OptometristaConsultaService;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/optometrista/consulta")
public class OptometristaConsultaController {

    private final OptometristaConsultaService consultaService;

    public OptometristaConsultaController(OptometristaConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping("/iniciar/{idAsignacion}")
    public ResponseEntity<?> iniciarConsulta(
            @PathVariable Integer idAsignacion,
            Principal principal
    ) {

        String username = principal.getName();

        consultaService.iniciarConsulta(idAsignacion, username);

        return ResponseEntity.ok(
                Map.of(
                        "mensaje", "Consulta iniciada correctamente",
                        "estadoOptometrista", "NO_DISPONIBLE",
                        "idAsignacion", idAsignacion
                )
        );
    }

    @PostMapping("/examen")
    public ResponseEntity<?> realizarExamen(
            @RequestBody ExamenRequestDTO examenRequest,
            Principal principal
    ) {

        String username = principal.getName();

        Integer idExamen = consultaService.registrarExamen(examenRequest, username);

        return ResponseEntity.ok(
                Map.of(
                        "mensaje", "Examen registrado correctamente",
                        "idExamen", idExamen,
                        "idAsignacion", examenRequest.getIdAsignacion()
                )
        );
    }

    @PostMapping("/finalizar/{idAsignacion}")
    public ResponseEntity<?> finalizarConsulta(
            @PathVariable Integer idAsignacion,
            Principal principal
    ) {

        String username = principal.getName();

        consultaService.finalizarConsulta(idAsignacion, username);

        return ResponseEntity.ok(
                Map.of(
                        "mensaje", "Consulta finalizada correctamente",
                        "estadoOptometrista", "DISPONIBLE",
                        "estadoAsignacion", "FINALIZADA",
                        "idAsignacion", idAsignacion
                )
        );
    }
}