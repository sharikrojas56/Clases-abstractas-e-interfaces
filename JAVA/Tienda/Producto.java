package tienda;

  abstract class Producto {
    protected String nombre;
    protected double precio;

    abstract void mostrarInfo();
}
