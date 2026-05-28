package upiicsa.dev.serviciooptometria.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
public class ExamenRequestDTO {

    private Integer idAsignacion;
    private String tipoExamen;
    private Map<String, Object> resultados;
    private Map<String, Object> especificacionesLentes;

}