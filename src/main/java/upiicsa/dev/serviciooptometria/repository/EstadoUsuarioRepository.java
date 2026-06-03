package upiicsa.dev.serviciooptometria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import upiicsa.dev.serviciooptometria.entity.EstadoUsuario;
import upiicsa.dev.serviciooptometria.entity.Sujeto;

import java.util.List;
import java.util.Optional;

public interface EstadoUsuarioRepository extends JpaRepository<EstadoUsuario, Integer> {

    Optional<EstadoUsuario> findBySujeto(Sujeto sujeto);

    Optional<EstadoUsuario> findBySujeto_IdSujeto(Integer idSujeto);

    @Query("""
            SELECT eu FROM EstadoUsuario eu
            JOIN PerfilLaboral pl ON pl.sujeto = eu.sujeto
            WHERE pl.idRol = :idRol AND eu.estado = :estado
            """)
    List<EstadoUsuario> findByRolAndEstado(
            @Param("idRol") Integer idRol,
            @Param("estado") String estado
    );
}