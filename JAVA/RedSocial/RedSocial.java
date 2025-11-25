
package redsocial;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

abstract class RedSocial {
    protected String usuario;
    protected LocalDate fechaCreacion;


    abstract void iniciarSesion();
}

