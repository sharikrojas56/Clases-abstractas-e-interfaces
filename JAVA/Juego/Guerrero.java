package juegos;

class Guerrero extends Personaje implements Habilidades {

    // Constructor con parámetros
    public Guerrero(String nombre, int nivel, double poder) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.poder = poder;
    }

    // Constructor sin parámetros
    public Guerrero() {
        this.nombre = "Aldur";
        this.nivel = 1;
        this.poder = 50.0;
    }

    // Constructor copia
    public Guerrero(Guerrero g) {
        this.nombre = g.nombre;
        this.nivel = g.nivel;
        this.poder = g.poder;
    }

    @Override
    void atacar() {
        System.out.println(nombre + " ataca con " + poder + " puntos de poder.");
    }

    @Override
    public void usarHabilidadEspecial() {
        System.out.println(nombre + " usa su habilidad especial: Golpe Berserker.");
    }

    @Override
    public void defender() {
        System.out.println(nombre + " se defiende levantando su escudo.");
    }
     }
    
class Main {
    public static void main(String[] args) {

        Guerrero g1 = new Guerrero("Tharos", 10, 240.5);
        Guerrero g2 = new Guerrero();  // usa valores por defecto
        Guerrero g3 = new Guerrero(g1); // copia

        g1.atacar();
        g1.usarHabilidadEspecial();
        g1.defender();

  } }   

