package upiicsa.dev.serviciooptometria.service;

import upiicsa.dev.serviciooptometria.dto.ExamenRequestDTO;

public interface OptometristaConsultaService {

    void iniciarConsulta(Integer idAsignacion, String username);

    Integer registrarExamen(ExamenRequestDTO examenRequest, String username);

    void finalizarConsulta(Integer idAsignacion, String username);
}