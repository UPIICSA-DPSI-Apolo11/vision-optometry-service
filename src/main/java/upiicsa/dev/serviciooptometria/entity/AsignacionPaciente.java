package upiicsa.dev.serviciooptometria.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Asignacion_Paciente")
public class AsignacionPaciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Asignacion")
    private Integer idAsignacion;

    @ManyToOne
    @JoinColumn(name = "ID_Paciente", referencedColumnName = "ID_Sujeto")
    private Sujeto paciente;

    @ManyToOne
    @JoinColumn(name = "ID_Optometrista", referencedColumnName = "ID_Sujeto")
    private Sujeto optometrista;

    @Column(name = "Estado_Asignacion")
    private String estadoAsignacion;

    @Column(name = "Fecha_Asignacion")
    private LocalDateTime fechaAsignacion;

    @Column(name = "Fecha_Fin")
    private LocalDateTime fechaFin;

    @Column(name = "Creado_Por")
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;

    public Integer getIdAsignacion() {
        return idAsignacion;
    }

    public void setIdAsignacion(Integer idAsignacion) {
        this.idAsignacion = idAsignacion;
    }

    public Sujeto getPaciente() {
        return paciente;
    }

    public void setPaciente(Sujeto paciente) {
        this.paciente = paciente;
    }

    public Sujeto getOptometrista() {
        return optometrista;
    }

    public void setOptometrista(Sujeto optometrista) {
        this.optometrista = optometrista;
    }

    public String getEstadoAsignacion() {
        return estadoAsignacion;
    }

    public void setEstadoAsignacion(String estadoAsignacion) {
        this.estadoAsignacion = estadoAsignacion;
    }

    public LocalDateTime getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDateTime fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getCreadoPor() {
        return creadoPor;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}