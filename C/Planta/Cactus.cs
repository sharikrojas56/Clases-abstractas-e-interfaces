using System;
class Cactus : Planta, IRegable
{
    // Constructor con parámetros
    public Cactus(string nombre, float altura)
    {
        this.nombre = nombre;
        this.altura = altura;
    }

    // Constructor sin parámetros
    public Cactus()
    {
        this.nombre = "Sin nombre";
        this.altura = 0.0f;
    }

    // Constructor copia
    public Cactus(Cactus otro)
    {
        this.nombre = otro.nombre;
        this.altura = otro.altura;
    }

    public override void Crecer()
    {
        Console.WriteLine($"{nombre} está creciendo lentamente...");
    }

    public void Regar()
    {
        Console.WriteLine($"{nombre} se riega muy poco porque es un cactus.");
    }
}
