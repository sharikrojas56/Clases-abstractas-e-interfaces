
package animal;
import java.time.LocalDate;

class Perro extends Animal implements Veterinaria{

    // Constructor con parámetros
    public Perro(String nombre, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
    }

    // Constructor sin parámetros
    public Perro() {
        this.nombre = "Firulais";
        this.fechaNacimiento = LocalDate.of(2020, 1, 15);
    }

    // Constructor copia
    public Perro(Perro p) {
        this.nombre = p.nombre;
        this.fechaNacimiento = p.fechaNacimiento;
    }

    @Override
    void hacerSonido() {
        System.out.println("Guau guau");
    }

    @Override
    public void vacunar() {
        System.out.println("Se aplicó la vacuna al perro.");
    }

    @Override
    public void alimentar() {
        System.out.println("El perro esta comiendo");
    }
}

class Main {
    public static void main(String[] args) {
        Perro perro = new Perro("mono", LocalDate.of(2021, 8, 12));

        perro.hacerSonido();
        perro.vacunar();
        perro.alimentar();
    }
}

