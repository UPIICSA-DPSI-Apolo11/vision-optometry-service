package upiicsa.dev.ServicioOptometria.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import upiicsa.dev.ServicioOptometria.Domain.Paciente;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class OptoController {

    private List<Paciente> pacientes = new ArrayList<>(Arrays.asList(
            new Paciente(123,"Rogelio",22,"Masculino","5591930034","garciavazquezrogelio3@gmail.com","Horticultura204", LocalDate.of(2003,5,28), LocalDate.of(2026,4,14),"normal"),
            new Paciente(124,"Ana Lopez",25,"Femenino","5512345678","ana.lopez@gmail.com","Av Central 123", LocalDate.of(1999,3,12), LocalDate.of(2026,4,15),"pendiente"),
            new Paciente(125,"Carlos Ruiz",30,"Masculino","5523456789","carlos.ruiz@gmail.com","Calle Norte 45", LocalDate.of(1994,7,20), LocalDate.of(2026,4,16),"normal"),
            new Paciente(126,"Maria Torres",28,"Femenino","5534567890","maria.torres@gmail.com","Colonia Roma 78", LocalDate.of(1996,1,5), LocalDate.of(2026,4,17),"en proceso"),
            new Paciente(127,"Luis Hernandez",35,"Masculino","5545678901","luis.hdz@gmail.com","Insurgentes Sur 456", LocalDate.of(1989,11,2), LocalDate.of(2026,4,18),"normal"),
            new Paciente(128,"Sofia Martinez",21,"Femenino","5556789012","sofia.mtz@gmail.com","Polanco 321", LocalDate.of(2004,6,14), LocalDate.of(2026,4,19),"pendiente"),
            new Paciente(129,"Diego Ramirez",27,"Masculino","5567890123","diego.ramirez@gmail.com","Centro 89", LocalDate.of(1997,9,9), LocalDate.of(2026,4,20),"normal"),
            new Paciente(130,"Laura Gomez",24,"Femenino","5578901234","laura.gomez@gmail.com","Doctores 567", LocalDate.of(2000,12,25), LocalDate.of(2026,4,21),"en proceso"),
            new Paciente(131,"Jorge Castillo",32,"Masculino","5589012345","jorge.castillo@gmail.com","Narvarte 654", LocalDate.of(1992,4,18), LocalDate.of(2026,4,22),"normal"),
            new Paciente(132,"Fernanda Cruz",29,"Femenino","5590123456","fernanda.cruz@gmail.com","Del Valle 222", LocalDate.of(1995,8,30), LocalDate.of(2026,4,23),"pendiente")
    ));

    /**
     *
     * Servicio rest para consultar lista de pacientes disponibles para atencion
     * metodo htpp GET
     * Retorna lista de pacientes
     * @return
     */
    @GetMapping("/pacientes")
    public List<Paciente> getPacientes(){
        return pacientes;
    }

    /**
     *
     * Servicio Rest para crear solicitud de fabricacion de lentes
     * Metodo HTTP POST
     */
    /*
    @PostMapping("/pacientes")
    public Paciente posPaciente(@RequestBody Paciente paciente){
        pacientes.add(pacientes);
        return pacientes;
    }

     */
}


