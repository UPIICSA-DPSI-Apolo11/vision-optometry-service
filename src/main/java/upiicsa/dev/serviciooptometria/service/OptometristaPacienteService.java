package upiicsa.dev.serviciooptometria.service;

import upiicsa.dev.serviciooptometria.entity.AsignacionPaciente;

import java.util.List;

public interface OptometristaPacienteService {

    List<AsignacionPaciente> obtenerPacientesAsignados(String username);
}