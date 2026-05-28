package upiicsa.dev.serviciooptometria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.serviciooptometria.entity.PerfilLaboral;
import upiicsa.dev.serviciooptometria.entity.Sujeto;

import java.util.Optional;

public interface PerfilLaboralRepository extends JpaRepository<PerfilLaboral, Integer> {

    Optional<PerfilLaboral> findBySujeto(Sujeto sujeto);
}