package upiicsa.dev.serviciooptometria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.serviciooptometria.entity.AsignacionPaciente;
import upiicsa.dev.serviciooptometria.entity.Sujeto;

import java.util.List;
import java.util.Optional;

public interface AsignacionPacienteRepository extends JpaRepository<AsignacionPaciente, Integer> {

    List<AsignacionPaciente> findByOptometristaAndEstadoAsignacion(
            Sujeto optometrista,
            String estadoAsignacion
    );

    Optional<AsignacionPaciente> findByIdAsignacionAndOptometrista(
            Integer idAsignacion,
            Sujeto optometrista
    );
}