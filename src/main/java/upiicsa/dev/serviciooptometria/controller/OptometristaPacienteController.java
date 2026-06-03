package upiicsa.dev.serviciooptometria.controller;

import org.springframework.web.bind.annotation.*;
import upiicsa.dev.serviciooptometria.entity.AsignacionPaciente;
import upiicsa.dev.serviciooptometria.service.OptometristaPacienteService;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/optometrista")
public class OptometristaPacienteController {

    private final OptometristaPacienteService optometristaPacienteService;

    public OptometristaPacienteController(
            OptometristaPacienteService optometristaPacienteService
    ) {
        this.optometristaPacienteService = optometristaPacienteService;
    }

    @GetMapping("/pacientes/asignados")
    public List<AsignacionPaciente> getPacientesAsignados(
            @RequestHeader(value = "X-Username", required = false) String xUsername
    ) {
        String username = xUsername != null ? xUsername : "opto.carmen";
        return optometristaPacienteService
                .obtenerPacientesAsignados(username);
    }
}