package upiicsa.dev.serviciooptometria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.serviciooptometria.entity.Sujeto;

public interface SujetoRepository extends JpaRepository<Sujeto, Integer> {
}