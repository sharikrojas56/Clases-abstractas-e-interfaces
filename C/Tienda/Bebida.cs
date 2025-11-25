using System;


class Bebida : Producto, IVenta
{
    // Constructor con parámetros
    public Bebida(string nombre, double precio)
    {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Constructor sin parámetros
    public Bebida()
    {
        this.nombre = "Sin nombre";
        this.precio = 0.0;
    }

    // Constructor copia
    public Bebida(Bebida otra)
    {
        this.nombre = otra.nombre;
        this.precio = otra.precio;
    }

    public override void MostrarInfo()
    {
        Console.WriteLine($"Bebida: {nombre} - Precio: ${precio}");
    }

    public void Vender()
    {
        Console.WriteLine($"Vendiendo la bebida {nombre}");
    }
}

