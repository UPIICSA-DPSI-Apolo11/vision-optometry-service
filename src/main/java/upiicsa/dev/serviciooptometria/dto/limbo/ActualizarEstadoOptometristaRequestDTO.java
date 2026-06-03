package upiicsa.dev.serviciooptometria.dto.limbo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ActualizarEstadoOptometristaRequestDTO {

    private Integer idOptometrista;
    private String estado;
}
