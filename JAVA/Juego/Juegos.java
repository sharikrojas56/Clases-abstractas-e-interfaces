package juegos;
import java.time.LocalDate;

abstract class Personaje {
    protected String nombre;  
    protected int nivel;
    protected double poder;

    abstract void atacar();
}


