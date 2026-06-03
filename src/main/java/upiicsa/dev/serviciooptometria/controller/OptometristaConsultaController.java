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
            @RequestHeader(value = "X-Username", required = false) String xUsername
    ) {

        String username = xUsername != null ? xUsername : "opto.carmen";

        consultaService.iniciarConsulta(idAsignacion, username);

        return ResponseEntity.ok(
                Map.of(
                        "mensaje", "Consulta iniciada correctamente",
                        "estadoOptometrista", "OCUPADO",
                        "idAsignacion", idAsignacion
                )
        );
    }

    @PostMapping("/examen")
    public ResponseEntity<?> realizarExamen(
            @RequestBody ExamenRequestDTO examenRequest,
            @RequestHeader(value = "X-Username", required = false) String xUsername
    ) {

        String username = xUsername != null ? xUsername : "opto.carmen";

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
            @RequestHeader(value = "X-Username", required = false) String xUsername
    ) {

        String username = xUsername != null ? xUsername : "opto.carmen";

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