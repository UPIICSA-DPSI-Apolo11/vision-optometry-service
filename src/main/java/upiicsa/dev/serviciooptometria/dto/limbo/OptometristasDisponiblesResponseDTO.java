package upiicsa.dev.serviciooptometria.dto.limbo;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OptometristasDisponiblesResponseDTO {

    private boolean exito;
    private List<OptometristaDisponibleDTO> optometristas;
    private int total;
}
