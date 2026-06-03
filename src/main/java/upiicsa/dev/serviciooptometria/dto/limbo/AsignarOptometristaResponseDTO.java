package upiicsa.dev.serviciooptometria.dto.limbo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AsignarOptometristaResponseDTO {

    private boolean exito;
    private Integer idOptometrista;
    private Integer idAsignacion;
    private String nombreOptometrista;
    private String apellidoOptometrista;
    private String mensaje;
}
