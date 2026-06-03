package upiicsa.dev.serviciooptometria.dto.limbo;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AsignarOptometristaRequestDTO {

    private Integer idPaciente;
    private String nombrePaciente;
    private String apellidoPaciente;
    private String curpPaciente;
    private String genero;
    private LocalDateTime fechaAsignacion;
    private String motivo;
    private String creadoPor;
}
