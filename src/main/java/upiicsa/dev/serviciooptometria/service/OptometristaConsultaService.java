package upiicsa.dev.serviciooptometria.service;

import upiicsa.dev.serviciooptometria.dto.ExamenRequestDTO;

public interface OptometristaConsultaService {

    void iniciarConsulta(Long idAsignacion, String username);

    Long registrarExamen(ExamenRequestDTO examenRequest, String username);

    void finalizarConsulta(Long idAsignacion, String username);
}