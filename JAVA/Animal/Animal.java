
package animal;
import java.time.LocalDate;

abstract class Animal {
    protected String nombre;
    protected LocalDate fechaNacimiento;

    abstract void hacerSonido();
}
    

