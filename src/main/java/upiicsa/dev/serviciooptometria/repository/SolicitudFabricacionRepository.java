package upiicsa.dev.serviciooptometria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.serviciooptometria.entity.SolicitudFabricacion;

public interface SolicitudFabricacionRepository extends JpaRepository<SolicitudFabricacion, Long> {
}