package upiicsa.dev.serviciooptometria.dto.limbo;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class ExamenEspecificacionesResponseDTO {

    private boolean exito;
    private Integer idExamen;
    private Map<String, Object> especificacionesLentes;
    private String mensaje;
}
