package upiicsa.dev.ServicioOptometria.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/optometrista/lentes")
public class OptometristaLentesController {
    public ResponseEntity<?> solicitarLentes(){
        return ResponseEntity.ok(null);
    }
}
