package upiicsa.dev.serviciooptometria.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "optometria.limbo")
public class OptometriaLimboProperties {

    private int idRolOptometrista = 2;

    public int getIdRolOptometrista() {
        return idRolOptometrista;
    }

    public void setIdRolOptometrista(int idRolOptometrista) {
        this.idRolOptometrista = idRolOptometrista;
    }
}
