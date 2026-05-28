package upiicsa.dev.serviciooptometria.service;

import upiicsa.dev.serviciooptometria.dto.EspecificacionesLentesRequestDTO;

public interface OptometristaLentesService {

    Integer registrarEspecificacionesLentes(
            EspecificacionesLentesRequestDTO request,
            String username
    );
}