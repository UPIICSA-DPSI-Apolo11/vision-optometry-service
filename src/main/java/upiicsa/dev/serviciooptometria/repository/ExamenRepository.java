package upiicsa.dev.serviciooptometria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.serviciooptometria.entity.AsignacionPaciente;
import upiicsa.dev.serviciooptometria.entity.Examen;

import java.util.Optional;

public interface ExamenRepository extends JpaRepository<Examen, Integer> {

    Optional<Examen> findTopByAsignacionOrderByFechaCreacionDesc(
            AsignacionPaciente asignacion
    );
}