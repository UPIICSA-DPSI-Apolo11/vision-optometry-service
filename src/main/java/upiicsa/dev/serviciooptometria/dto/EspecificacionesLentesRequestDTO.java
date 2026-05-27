package upiicsa.dev.serviciooptometria.dto;

import java.util.Map;

public class EspecificacionesLentesRequestDTO {

    private Long idExamen;

    private Long idAsignacion;

    private Map<String, Object> especificacionesLentes;

    public Long getIdExamen() {
        return idExamen;
    }

    public void setIdExamen(Long idExamen) {
        this.idExamen = idExamen;
    }

    public Long getIdAsignacion() {
        return idAsignacion;
    }

    public void setIdAsignacion(Long idAsignacion) {
        this.idAsignacion = idAsignacion;
    }

    public Map<String, Object> getEspecificacionesLentes() {
        return especificacionesLentes;
    }

    public void setEspecificacionesLentes(Map<String, Object> especificacionesLentes) {
        this.especificacionesLentes = especificacionesLentes;
    }
}