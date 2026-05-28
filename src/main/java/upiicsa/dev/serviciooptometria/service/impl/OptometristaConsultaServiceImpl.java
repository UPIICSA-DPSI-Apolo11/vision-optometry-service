package upiicsa.dev.serviciooptometria.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.serviciooptometria.dto.ExamenRequestDTO;
import upiicsa.dev.serviciooptometria.entity.*;
import upiicsa.dev.serviciooptometria.exception.RecursoNoEncontradoException;
import upiicsa.dev.serviciooptometria.exception.ReglaNegocioException;
import upiicsa.dev.serviciooptometria.repository.*;
import upiicsa.dev.serviciooptometria.service.OptometristaConsultaService;

import java.time.LocalDateTime;

@Service
public class OptometristaConsultaServiceImpl implements OptometristaConsultaService {

    private final CredencialesRepository credencialesRepository;
    private final AsignacionPacienteRepository asignacionPacienteRepository;
    private final EstadoUsuarioRepository estadoUsuarioRepository;
    private final PerfilLaboralRepository perfilLaboralRepository;
    private final ExamenRepository examenRepository;

    public OptometristaConsultaServiceImpl(
            CredencialesRepository credencialesRepository,
            AsignacionPacienteRepository asignacionPacienteRepository,
            EstadoUsuarioRepository estadoUsuarioRepository,
            PerfilLaboralRepository perfilLaboralRepository,
            ExamenRepository examenRepository
    ) {
        this.credencialesRepository = credencialesRepository;
        this.asignacionPacienteRepository = asignacionPacienteRepository;
        this.estadoUsuarioRepository = estadoUsuarioRepository;
        this.perfilLaboralRepository = perfilLaboralRepository;
        this.examenRepository = examenRepository;
    }

    @Override
    @Transactional
    public void iniciarConsulta(Integer idAsignacion, String username) {

        Sujeto optometrista = obtenerSujetoPorUsername(username);

        AsignacionPaciente asignacion = asignacionPacienteRepository
                .findByIdAsignacionAndOptometrista(idAsignacion, optometrista)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Asignación no encontrada para este optometrista"
                ));

        if (!"ACTIVA".equalsIgnoreCase(asignacion.getEstadoAsignacion())) {
            throw new ReglaNegocioException(
                    "La asignación no está activa"
            );
        }

        EstadoUsuario estadoUsuario = estadoUsuarioRepository.findBySujeto(optometrista)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Estado de usuario no encontrado"
                ));

        estadoUsuario.setEstado("NO_DISPONIBLE");
        estadoUsuario.setFechaActualizacion(LocalDateTime.now());

        estadoUsuarioRepository.save(estadoUsuario);
    }

    @Override
    @Transactional
    public Integer registrarExamen(ExamenRequestDTO examenRequest, String username) {

        Sujeto optometrista = obtenerSujetoPorUsername(username);

        AsignacionPaciente asignacion = asignacionPacienteRepository
                .findByIdAsignacionAndOptometrista(
                        examenRequest.getIdAsignacion(),
                        optometrista
                )
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Asignación no encontrada para este optometrista"
                ));

        PerfilLaboral perfilLaboral = perfilLaboralRepository.findBySujeto(optometrista)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Perfil laboral no encontrado"
                ));

        Examen examen = new Examen();
        examen.setPaciente(asignacion.getPaciente());
        examen.setUsuarioCaptura(optometrista);
        examen.setIdSucursal(perfilLaboral.getIdSucursal());
        examen.setAsignacion(asignacion);
        examen.setTipoExamen(examenRequest.getTipoExamen());
        examen.setFecha(LocalDateTime.now());
        examen.setResultados(examenRequest.getResultados());
        examen.setEspecificacionesLentes(examenRequest.getEspecificacionesLentes());
        examen.setCreadoPor(username);
        examen.setFechaCreacion(LocalDateTime.now());

        Examen examenGuardado = examenRepository.save(examen);

        return examenGuardado.getIdExamen();
    }

    @Override
    @Transactional
    public void finalizarConsulta(Integer idAsignacion, String username) {

        Sujeto optometrista = obtenerSujetoPorUsername(username);

        AsignacionPaciente asignacion = asignacionPacienteRepository
                .findByIdAsignacionAndOptometrista(idAsignacion, optometrista)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Asignación no encontrada para este optometrista"
                ));

        asignacion.setEstadoAsignacion("FINALIZADA");
        asignacion.setFechaFin(LocalDateTime.now());

        asignacionPacienteRepository.save(asignacion);

        EstadoUsuario estadoUsuario = estadoUsuarioRepository.findBySujeto(optometrista)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Estado de usuario no encontrado"
                ));

        estadoUsuario.setEstado("DISPONIBLE");
        estadoUsuario.setFechaActualizacion(LocalDateTime.now());

        estadoUsuarioRepository.save(estadoUsuario);
    }

    private Sujeto obtenerSujetoPorUsername(String username) {

        Credenciales credencial = credencialesRepository.findByUsername(username)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Usuario no encontrado"
                ));

        return credencial.getSujeto();
    }
}