package upiicsa.dev.serviciooptometria.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "Solicitud_Fabricacion")
public class SolicitudFabricacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Solicitud")
    private Long idSolicitud;

    @ManyToOne
    @JoinColumn(name = "ID_Examen", referencedColumnName = "IDExamen")
    private Examen examen;

    @ManyToOne
    @JoinColumn(name = "ID_Asignacion", referencedColumnName = "ID_Asignacion")
    private AsignacionPaciente asignacion;

    @ManyToOne
    @JoinColumn(name = "ID_Optometrista", referencedColumnName = "ID_Sujeto")
    private Sujeto optometrista;

    @Column(name = "Estado_Solicitud")
    private String estadoSolicitud;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "Especificaciones", columnDefinition = "json")
    private Map<String, Object> especificaciones;

    @Column(name = "Comentarios")
    private String comentarios;

    @Column(name = "Creado_Por")
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por")
    private String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    private LocalDateTime fechaModificacion;

    public Long getIdSolicitud() { return idSolicitud; }
    public void setIdSolicitud(Long idSolicitud) { this.idSolicitud = idSolicitud; }

    public Examen getExamen() { return examen; }
    public void setExamen(Examen examen) { this.examen = examen; }

    public AsignacionPaciente getAsignacion() { return asignacion; }
    public void setAsignacion(AsignacionPaciente asignacion) { this.asignacion = asignacion; }

    public Sujeto getOptometrista() { return optometrista; }
    public void setOptometrista(Sujeto optometrista) { this.optometrista = optometrista; }

    public String getEstadoSolicitud() { return estadoSolicitud; }
    public void setEstadoSolicitud(String estadoSolicitud) { this.estadoSolicitud = estadoSolicitud; }

    public Map<String, Object> getEspecificaciones() { return especificaciones; }
    public void setEspecificaciones(Map<String, Object> especificaciones) { this.especificaciones = especificaciones; }

    public String getComentarios() { return comentarios; }
    public void setComentarios(String comentarios) { this.comentarios = comentarios; }

    public String getCreadoPor() { return creadoPor; }
    public void setCreadoPor(String creadoPor) { this.creadoPor = creadoPor; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getModificadoPor() { return modificadoPor; }
    public void setModificadoPor(String modificadoPor) { this.modificadoPor = modificadoPor; }

    public LocalDateTime getFechaModificacion() { return fechaModificacion; }
    public void setFechaModificacion(LocalDateTime fechaModificacion) { this.fechaModificacion = fechaModificacion; }
}