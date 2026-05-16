package upiicsa.dev.serviciooptometria.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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
            Principal principal
    ) {

        String username = principal.getName();

        return optometristaPacienteService
                .obtenerPacientesAsignados(username);
    }
}