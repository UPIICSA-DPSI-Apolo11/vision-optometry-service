package upiicsa.dev.ServicioOptometria.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/optometrista/consulta")

public class OptometristaConsultaController {
    @PostMapping("/iniciar")
    public ResponseEntity<?> iniciarConsulta(){
     return ResponseEntity.ok().build();
    }
    @PostMapping("/examen")
    public ResponseEntity<?> realizarExamen(){
        return ResponseEntity.ok(null);
    }
    @PostMapping("/finalizar")
    public ResponseEntity<?> finalizarConsulta(){
        return ResponseEntity.ok(null);
    }
}
