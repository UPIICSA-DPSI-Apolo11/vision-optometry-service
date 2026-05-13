package upiicsa.dev.serviciooptometria.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.serviciooptometria.dto.SolicitudFabricacionRequestDTO;
import upiicsa.dev.serviciooptometria.entity.*;
import upiicsa.dev.serviciooptometria.repository.*;
import upiicsa.dev.serviciooptometria.service.OptometristaLentesService;

import java.time.LocalDateTime;

@Service
public class OptometristaLentesServiceImpl implements OptometristaLentesService {

    private final CredencialesRepository credencialesRepository;
    private final AsignacionPacienteRepository asignacionPacienteRepository;
    private final ExamenRepository examenRepository;
    private final SolicitudFabricacionRepository solicitudFabricacionRepository;

    public OptometristaLentesServiceImpl(
            CredencialesRepository credencialesRepository,
            AsignacionPacienteRepository asignacionPacienteRepository,
            ExamenRepository examenRepository,
            SolicitudFabricacionRepository solicitudFabricacionRepository
    ) {
        this.credencialesRepository = credencialesRepository;
        this.asignacionPacienteRepository = asignacionPacienteRepository;
        this.examenRepository = examenRepository;
        this.solicitudFabricacionRepository = solicitudFabricacionRepository;
    }

    @Override
    @Transactional
    public Long registrarSolicitudFabricacion(
            SolicitudFabricacionRequestDTO request,
            String username
    ) {

        Sujeto optometrista = obtenerSujetoPorUsername(username);

        AsignacionPaciente asignacion = asignacionPacienteRepository
                .findByIdAsignacionAndOptometrista(request.getIdAsignacion(), optometrista)
                .orElseThrow(() -> new RuntimeException("Asignación no encontrada para este optometrista"));

        Examen examen = examenRepository.findById(request.getIdExamen())
                .orElseThrow(() -> new RuntimeException("Examen no encontrado"));

        SolicitudFabricacion solicitud = new SolicitudFabricacion();
        solicitud.setExamen(examen);
        solicitud.setAsignacion(asignacion);
        solicitud.setOptometrista(optometrista);
        solicitud.setEstadoSolicitud("PENDIENTE");
        solicitud.setEspecificaciones(request.getEspecificaciones());
        solicitud.setComentarios(request.getComentarios());
        solicitud.setCreadoPor(username);
        solicitud.setFechaCreacion(LocalDateTime.now());

        SolicitudFabricacion solicitudGuardada = solicitudFabricacionRepository.save(solicitud);

        return solicitudGuardada.getIdSolicitud();
    }

    private Sujeto obtenerSujetoPorUsername(String username) {
        Credenciales credencial = credencialesRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return credencial.getSujeto();
    }
}