package upiicsa.dev.serviciooptometria.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.serviciooptometria.config.OptometriaLimboProperties;
import upiicsa.dev.serviciooptometria.dto.limbo.*;
import upiicsa.dev.serviciooptometria.entity.AsignacionPaciente;
import upiicsa.dev.serviciooptometria.entity.EstadoUsuario;
import upiicsa.dev.serviciooptometria.entity.Examen;
import upiicsa.dev.serviciooptometria.entity.Sujeto;
import upiicsa.dev.serviciooptometria.repository.AsignacionPacienteRepository;
import upiicsa.dev.serviciooptometria.repository.EstadoUsuarioRepository;
import upiicsa.dev.serviciooptometria.repository.ExamenRepository;
import upiicsa.dev.serviciooptometria.repository.SujetoRepository;
import upiicsa.dev.serviciooptometria.service.OptometryLimboService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class OptometryLimboServiceImpl implements OptometryLimboService {

    private static final String ESTADO_DISPONIBLE = "DISPONIBLE";
    private static final String ESTADO_OCUPADO = "OCUPADO";
    private static final Set<String> ESTADOS_VALIDOS = Set.of("DISPONIBLE", "OCUPADO", "FUERA");

    private final EstadoUsuarioRepository estadoUsuarioRepository;
    private final AsignacionPacienteRepository asignacionPacienteRepository;
    private final SujetoRepository sujetoRepository;
    private final ExamenRepository examenRepository;
    private final OptometriaLimboProperties limboProperties;

    public OptometryLimboServiceImpl(
            EstadoUsuarioRepository estadoUsuarioRepository,
            AsignacionPacienteRepository asignacionPacienteRepository,
            SujetoRepository sujetoRepository,
            ExamenRepository examenRepository,
            OptometriaLimboProperties limboProperties
    ) {
        this.estadoUsuarioRepository = estadoUsuarioRepository;
        this.asignacionPacienteRepository = asignacionPacienteRepository;
        this.sujetoRepository = sujetoRepository;
        this.examenRepository = examenRepository;
        this.limboProperties = limboProperties;
    }

    @Override
    @Transactional(readOnly = true)
    public OptometristasDisponiblesResponseDTO listarOptometristasDisponibles() {

        List<EstadoUsuario> disponibles = estadoUsuarioRepository.findByRolAndEstado(
                limboProperties.getIdRolOptometrista(),
                ESTADO_DISPONIBLE
        );

        List<OptometristaDisponibleDTO> optometristas = disponibles.stream()
                .map(this::mapearOptometristaDisponible)
                .toList();

        OptometristasDisponiblesResponseDTO response = new OptometristasDisponiblesResponseDTO();
        response.setExito(true);
        response.setOptometristas(optometristas);
        response.setTotal(optometristas.size());
        return response;
    }

    @Override
    @Transactional
    public AsignarOptometristaResponseDTO asignarOptometrista(AsignarOptometristaRequestDTO request) {

        AsignarOptometristaResponseDTO response = new AsignarOptometristaResponseDTO();

        if (request.getIdPaciente() == null) {
            response.setExito(false);
            response.setMensaje("El idPaciente es obligatorio");
            return response;
        }

        if (!sujetoRepository.existsById(request.getIdPaciente())) {
            response.setExito(false);
            response.setMensaje("Paciente no encontrado con ID: " + request.getIdPaciente());
            return response;
        }

        List<EstadoUsuario> disponibles = estadoUsuarioRepository.findByRolAndEstado(
                limboProperties.getIdRolOptometrista(),
                ESTADO_DISPONIBLE
        );

        if (disponibles.isEmpty()) {
            response.setExito(false);
            response.setMensaje("No hay optometristas disponibles en este momento");
            return response;
        }

        EstadoUsuario estadoOptometrista = disponibles.get(0);
        Sujeto optometrista = estadoOptometrista.getSujeto();
        Sujeto paciente = sujetoRepository.getReferenceById(request.getIdPaciente());

        LocalDateTime fechaAsignacion = request.getFechaAsignacion() != null
                ? request.getFechaAsignacion()
                : LocalDateTime.now();

        AsignacionPaciente asignacion = new AsignacionPaciente();
        asignacion.setPaciente(paciente);
        asignacion.setOptometrista(optometrista);
        asignacion.setEstadoAsignacion("ACTIVA");
        asignacion.setFechaAsignacion(fechaAsignacion);
        asignacion.setCreadoPor(request.getCreadoPor() != null ? request.getCreadoPor() : "limbo");
        asignacion.setFechaCreacion(LocalDateTime.now());

        AsignacionPaciente asignacionGuardada = asignacionPacienteRepository.save(asignacion);

        estadoOptometrista.setEstado(ESTADO_OCUPADO);
        estadoOptometrista.setFechaActualizacion(LocalDateTime.now());
        estadoUsuarioRepository.save(estadoOptometrista);

        response.setExito(true);
        response.setIdOptometrista(optometrista.getIdSujeto());
        response.setIdAsignacion(asignacionGuardada.getIdAsignacion());
        response.setNombreOptometrista(optometrista.getNombre());
        response.setApellidoOptometrista(optometrista.getApellidoPaterno());
        response.setMensaje("Optometrista asignado exitosamente");
        return response;
    }

    @Override
    @Transactional
    public ActualizarEstadoResponseDTO actualizarEstadoOptometrista(
            ActualizarEstadoOptometristaRequestDTO request
    ) {

        ActualizarEstadoResponseDTO response = new ActualizarEstadoResponseDTO();

        if (request.getIdOptometrista() == null) {
            response.setExito(false);
            response.setMensaje("El idOptometrista es obligatorio");
            return response;
        }

        if (request.getEstado() == null || !ESTADOS_VALIDOS.contains(request.getEstado().toUpperCase())) {
            response.setExito(false);
            response.setMensaje("Estado inválido. Use: DISPONIBLE, OCUPADO o FUERA");
            return response;
        }

        EstadoUsuario estadoUsuario = estadoUsuarioRepository
                .findBySujeto_IdSujeto(request.getIdOptometrista())
                .orElse(null);

        if (estadoUsuario == null) {
            response.setExito(false);
            response.setMensaje("Estado de usuario no encontrado para el optometrista");
            return response;
        }

        estadoUsuario.setEstado(request.getEstado().toUpperCase());
        estadoUsuario.setFechaActualizacion(LocalDateTime.now());
        estadoUsuarioRepository.save(estadoUsuario);

        response.setExito(true);
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public ExamenEspecificacionesResponseDTO obtenerEspecificacionesExamen(Integer idExamen) {

        ExamenEspecificacionesResponseDTO response = new ExamenEspecificacionesResponseDTO();

        Examen examen = examenRepository.findById(idExamen).orElse(null);
        if (examen == null) {
            response.setExito(false);
            response.setMensaje("Examen no encontrado con ID: " + idExamen);
            return response;
        }

        if (examen.getEspecificacionesLentes() == null || examen.getEspecificacionesLentes().isEmpty()) {
            response.setExito(false);
            response.setIdExamen(idExamen);
            response.setMensaje("El examen no tiene especificaciones de lentes registradas");
            return response;
        }

        response.setExito(true);
        response.setIdExamen(examen.getIdExamen());
        response.setEspecificacionesLentes(examen.getEspecificacionesLentes());
        return response;
    }

    private OptometristaDisponibleDTO mapearOptometristaDisponible(EstadoUsuario estadoUsuario) {

        Sujeto sujeto = estadoUsuario.getSujeto();
        OptometristaDisponibleDTO dto = new OptometristaDisponibleDTO();
        dto.setIdSujeto(sujeto.getIdSujeto());
        dto.setNombre(sujeto.getNombre());
        dto.setApellidoPaterno(sujeto.getApellidoPaterno());
        dto.setEstado(estadoUsuario.getEstado());
        return dto;
    }
}
