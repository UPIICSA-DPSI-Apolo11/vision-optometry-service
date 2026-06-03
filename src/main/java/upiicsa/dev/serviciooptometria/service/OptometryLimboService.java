package upiicsa.dev.serviciooptometria.service;

import upiicsa.dev.serviciooptometria.dto.limbo.*;

public interface OptometryLimboService {

    OptometristasDisponiblesResponseDTO listarOptometristasDisponibles();

    AsignarOptometristaResponseDTO asignarOptometrista(AsignarOptometristaRequestDTO request);

    ActualizarEstadoResponseDTO actualizarEstadoOptometrista(ActualizarEstadoOptometristaRequestDTO request);

    ExamenEspecificacionesResponseDTO obtenerEspecificacionesExamen(Integer idExamen);
}
