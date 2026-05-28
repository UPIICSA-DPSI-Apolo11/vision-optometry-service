package upiicsa.dev.serviciooptometria.dto;

import java.util.Map;

public class EspecificacionesLentesRequestDTO {

    private Integer idExamen;

    private Integer idAsignacion;

    private Map<String, Object> especificacionesLentes;

    public Integer getIdExamen() {
        return idExamen;
    }

    public void setIdExamen(Integer idExamen) {
        this.idExamen = idExamen;
    }

    public Integer getIdAsignacion() {
        return idAsignacion;
    }

    public void setIdAsignacion(Integer idAsignacion) {
        this.idAsignacion = idAsignacion;
    }

    public Map<String, Object> getEspecificacionesLentes() {
        return especificacionesLentes;
    }

    public void setEspecificacionesLentes(Map<String, Object> especificacionesLentes) {
        this.especificacionesLentes = especificacionesLentes;
    }
}