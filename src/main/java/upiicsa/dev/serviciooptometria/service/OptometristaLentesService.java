package upiicsa.dev.serviciooptometria.service;

import upiicsa.dev.serviciooptometria.dto.SolicitudFabricacionRequestDTO;

public interface OptometristaLentesService {

    Long registrarSolicitudFabricacion(SolicitudFabricacionRequestDTO request, String username);
}