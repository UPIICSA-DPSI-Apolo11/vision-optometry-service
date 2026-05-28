package upiicsa.dev.serviciooptometria.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "Examen")
public class Examen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDExamen")
    private Integer idExamen;

    @ManyToOne
    @JoinColumn(name = "ID_Sujeto", referencedColumnName = "ID_Sujeto")
    private Sujeto paciente;

    @ManyToOne
    @JoinColumn(name = "ID_Usuario_Captura", referencedColumnName = "ID_Sujeto")
    private Sujeto usuarioCaptura;

    @Column(name = "ID_Sucursal")
    private Integer idSucursal;

    @ManyToOne
    @JoinColumn(name = "ID_Asignacion", referencedColumnName = "ID_Asignacion")
    private AsignacionPaciente asignacion;

    @Column(name = "Tipo_Examen")
    private String tipoExamen;

    @Column(name = "Fecha")
    private LocalDateTime fecha;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "Resultados", columnDefinition = "json")
    private Map<String, Object> resultados;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "Especificaciones_Lentes", columnDefinition = "json")
    private Map<String, Object> especificacionesLentes;

    @Column(name = "Creado_Por")
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por")
    private String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    private LocalDateTime fechaModificacion;

    public Integer getIdExamen() {
        return idExamen;
    }

    public void setIdExamen(Integer idExamen) {
        this.idExamen = idExamen;
    }

    public Sujeto getPaciente() {
        return paciente;
    }

    public void setPaciente(Sujeto paciente) {
        this.paciente = paciente;
    }

    public Sujeto getUsuarioCaptura() {
        return usuarioCaptura;
    }

    public void setUsuarioCaptura(Sujeto usuarioCaptura) {
        this.usuarioCaptura = usuarioCaptura;
    }

    public Integer getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(Integer idSucursal) {
        this.idSucursal = idSucursal;
    }

    public AsignacionPaciente getAsignacion() {
        return asignacion;
    }

    public void setAsignacion(AsignacionPaciente asignacion) {
        this.asignacion = asignacion;
    }

    public String getTipoExamen() {
        return tipoExamen;
    }

    public void setTipoExamen(String tipoExamen) {
        this.tipoExamen = tipoExamen;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public Map<String, Object> getResultados() {
        return resultados;
    }

    public void setResultados(Map<String, Object> resultados) {
        this.resultados = resultados;
    }

    public Map<String, Object> getEspecificacionesLentes() {
        return especificacionesLentes;
    }

    public void setEspecificacionesLentes(Map<String, Object> especificacionesLentes) {
        this.especificacionesLentes = especificacionesLentes;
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

    public String getModificadoPor() {
        return modificadoPor;
    }

    public void setModificadoPor(String modificadoPor) {
        this.modificadoPor = modificadoPor;
    }

    public LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(LocalDateTime fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }
}