package upiicsa.dev.serviciooptometria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.serviciooptometria.entity.Credenciales;

import java.util.Optional;

public interface CredencialesRepository extends JpaRepository<Credenciales, Integer> {

    Optional<Credenciales> findByUsername(String username);
}