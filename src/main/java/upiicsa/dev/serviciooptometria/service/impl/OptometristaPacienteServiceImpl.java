package upiicsa.dev.serviciooptometria.service.impl;

import org.springframework.stereotype.Service;
import upiicsa.dev.serviciooptometria.entity.AsignacionPaciente;
import upiicsa.dev.serviciooptometria.entity.Credenciales;
import upiicsa.dev.serviciooptometria.entity.Sujeto;
import upiicsa.dev.serviciooptometria.exception.RecursoNoEncontradoException;
import upiicsa.dev.serviciooptometria.repository.AsignacionPacienteRepository;
import upiicsa.dev.serviciooptometria.repository.CredencialesRepository;
import upiicsa.dev.serviciooptometria.service.OptometristaPacienteService;

import java.util.List;

@Service
public class OptometristaPacienteServiceImpl implements OptometristaPacienteService {

    private final CredencialesRepository credencialesRepository;
    private final AsignacionPacienteRepository asignacionPacienteRepository;

    public OptometristaPacienteServiceImpl(
            CredencialesRepository credencialesRepository,
            AsignacionPacienteRepository asignacionPacienteRepository
    ) {
        this.credencialesRepository = credencialesRepository;
        this.asignacionPacienteRepository = asignacionPacienteRepository;
    }

    @Override
    public List<AsignacionPaciente> obtenerPacientesAsignados(String username) {

        Credenciales credencial = credencialesRepository.findByUsername(username)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado en Credenciales"));

        Sujeto optometrista = credencial.getSujeto();

        return asignacionPacienteRepository
                .findByOptometristaAndEstadoAsignacion(optometrista, "ACTIVA");
    }
}