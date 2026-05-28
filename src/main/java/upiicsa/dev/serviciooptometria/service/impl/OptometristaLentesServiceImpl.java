package upiicsa.dev.serviciooptometria.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.serviciooptometria.dto.EspecificacionesLentesRequestDTO;
import upiicsa.dev.serviciooptometria.entity.AsignacionPaciente;
import upiicsa.dev.serviciooptometria.entity.Credenciales;
import upiicsa.dev.serviciooptometria.entity.Examen;
import upiicsa.dev.serviciooptometria.entity.Sujeto;
import upiicsa.dev.serviciooptometria.exception.RecursoNoEncontradoException;
import upiicsa.dev.serviciooptometria.repository.AsignacionPacienteRepository;
import upiicsa.dev.serviciooptometria.repository.CredencialesRepository;
import upiicsa.dev.serviciooptometria.repository.ExamenRepository;
import upiicsa.dev.serviciooptometria.service.OptometristaLentesService;

@Service
public class OptometristaLentesServiceImpl implements OptometristaLentesService {

    private final CredencialesRepository credencialesRepository;
    private final AsignacionPacienteRepository asignacionPacienteRepository;
    private final ExamenRepository examenRepository;

    public OptometristaLentesServiceImpl(
            CredencialesRepository credencialesRepository,
            AsignacionPacienteRepository asignacionPacienteRepository,
            ExamenRepository examenRepository
    ) {
        this.credencialesRepository = credencialesRepository;
        this.asignacionPacienteRepository = asignacionPacienteRepository;
        this.examenRepository = examenRepository;
    }

    @Override
    @Transactional
    public Integer registrarEspecificacionesLentes(
            EspecificacionesLentesRequestDTO request,
            String username
    ) {

        Sujeto optometrista = obtenerSujetoPorUsername(username);

        AsignacionPaciente asignacion = asignacionPacienteRepository
                .findByIdAsignacionAndOptometrista(
                        request.getIdAsignacion(),
                        optometrista
                )
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Asignación no encontrada para este optometrista"
                ));

        Examen examen = examenRepository.findById(request.getIdExamen())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Examen no encontrado"
                ));

        if (!examen.getAsignacion().getIdAsignacion().equals(
                asignacion.getIdAsignacion()
        )) {
            throw new RecursoNoEncontradoException(
                    "El examen no pertenece a la asignación indicada"
            );
        }

        examen.setEspecificacionesLentes(
                request.getEspecificacionesLentes()
        );

        Examen examenGuardado = examenRepository.save(examen);

        return examenGuardado.getIdExamen();
    }

    private Sujeto obtenerSujetoPorUsername(String username) {

        Credenciales credencial = credencialesRepository.findByUsername(username)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Usuario no encontrado"
                ));

        return credencial.getSujeto();
    }
}