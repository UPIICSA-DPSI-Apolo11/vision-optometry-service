package upiicsa.dev.serviciooptometria.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Estado_Usuario")
public class EstadoUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Estado_Usuario")
    private Long idEstadoUsuario;

    @ManyToOne
    @JoinColumn(name = "ID_Sujeto", referencedColumnName = "ID_Sujeto")
    private Sujeto sujeto;

    @Column(name = "Estado")
    private String estado;

    @Column(name = "Fecha_Actualizacion")
    private LocalDateTime fechaActualizacion;

    public Long getIdEstadoUsuario() {
        return idEstadoUsuario;
    }

    public void setIdEstadoUsuario(Long idEstadoUsuario) {
        this.idEstadoUsuario = idEstadoUsuario;
    }

    public Sujeto getSujeto() {
        return sujeto;
    }

    public void setSujeto(Sujeto sujeto) {
        this.sujeto = sujeto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}