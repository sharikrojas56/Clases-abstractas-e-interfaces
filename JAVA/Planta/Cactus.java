package planta;

class Cactus extends Planta implements Regable {

    public Cactus(String nombre, float altura) {
        this.nombre = nombre;
        this.altura = altura;
    }

    // Constructor sin parámetros
    public Cactus() {
        this.nombre = "Sin nombre";
        this.altura = 0.0f;
    }

    // Constructor copia
    public Cactus(Cactus otro) {
        this.nombre = otro.nombre;
        this.altura = otro.altura;
    }

    @Override
    void crecer() {
        System.out.println(nombre + " está creciendo lentamente...");
    }

    @Override
    public void regar() {
        System.out.println(nombre + " se riega muy poco porque es un cactus.");
    }


    public class Main {
    public static void main(String[] args) {

        Cactus c = new Cactus("Cactus Verde", 12);

        c.crecer();
        c.regar();
    }
}

}
