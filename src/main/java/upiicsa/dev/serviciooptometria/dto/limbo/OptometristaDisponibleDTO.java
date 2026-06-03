package upiicsa.dev.serviciooptometria.dto.limbo;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OptometristaDisponibleDTO {

    private Integer idSujeto;
    private String nombre;
    private String apellidoPaterno;
    private String estado;
}
