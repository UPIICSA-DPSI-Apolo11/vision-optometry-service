package upiicsa.dev.serviciooptometria.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.serviciooptometria.dto.SolicitudFabricacionRequestDTO;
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

    @PostMapping("/solicitar")
    public ResponseEntity<?> solicitarLentes(
            @RequestBody SolicitudFabricacionRequestDTO request,
            Principal principal
    ) {
        String username = principal.getName();

        Long idSolicitud = lentesService.registrarSolicitudFabricacion(request, username);

        return ResponseEntity.ok(
                Map.of(
                        "mensaje", "Solicitud de fabricación de lentes registrada correctamente",
                        "idSolicitud", idSolicitud,
                        "estadoSolicitud", "PENDIENTE",
                        "idExamen", request.getIdExamen(),
                        "idAsignacion", request.getIdAsignacion()
                )
        );
    }
}