package upiicsa.dev.serviciooptometria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.serviciooptometria.entity.EstadoUsuario;
import upiicsa.dev.serviciooptometria.entity.Sujeto;

import java.util.Optional;

public interface EstadoUsuarioRepository extends JpaRepository<EstadoUsuario, Integer> {

    Optional<EstadoUsuario> findBySujeto(Sujeto sujeto);
}