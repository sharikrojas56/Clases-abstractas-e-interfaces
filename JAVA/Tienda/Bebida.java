package tienda;
class Bebida extends Producto implements Venta {

    public Bebida(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    // Constructor sin parámetros
    public Bebida() {
        this.nombre = "Sin nombre";
        this.precio = 0.0;
    }

    // Constructor copia
    public Bebida(Bebida otra) {
        this.nombre = otra.nombre;
        this.precio = otra.precio;
    }
   


    @Override
    void mostrarInfo() {
        System.out.println("Bebida: " + nombre + " - Precio: $" + precio);
    }

    @Override
    public void vender() {
        System.out.println("Vendiendo la bebida " + nombre);
    }
    
    public class Main {
        public static void main(String[] args) {

            Bebida b = new Bebida("Coca Cola", 3500);

            b.mostrarInfo();
            b.vender();
    }
}
}

