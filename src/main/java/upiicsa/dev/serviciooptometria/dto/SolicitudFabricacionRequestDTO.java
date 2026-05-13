package upiicsa.dev.serviciooptometria.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
public class SolicitudFabricacionRequestDTO {

    private Long idExamen;
    private Long idAsignacion;
    private String comentarios;
    private Map<String, Object> especificaciones;

}