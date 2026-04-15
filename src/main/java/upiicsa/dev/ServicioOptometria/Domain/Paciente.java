package upiicsa.dev.ServicioOptometria.Domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter

public class Paciente {
    private int ID;
    private String nombre;
    private int edad;
    private String sexo;
    private String telefono;
    private String email;
    private String direccion;
    private LocalDate fechaNacimiento;
    private LocalDate citaFecha;
    private String estadoConsulta;



}



