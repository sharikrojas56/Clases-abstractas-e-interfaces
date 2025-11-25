using System;
class Guerrero : Personaje, IHabilidades
{
    // Constructor con parámetros
    public Guerrero(string nombre, int nivel, double poder)
    {
        this.nombre = nombre;
        this.nivel = nivel;
        this.poder = poder;
    }

    // Constructor sin parámetros
    public Guerrero()
    {
        this.nombre = "Aldur";
        this.nivel = 1;
        this.poder = 50.0;
    }

    // Constructor copia
    public Guerrero(Guerrero g)
    {
        this.nombre = g.nombre;
        this.nivel = g.nivel;
        this.poder = g.poder;
    }

    public override void Atacar()
    {
        Console.WriteLine($"{nombre} ataca con {poder} puntos de poder.");
    }

    public void UsarHabilidadEspecial()
    {
        Console.WriteLine($"{nombre} usa su habilidad especial: Golpe Berserker.");
    }

    public void Defender()
    {
        Console.WriteLine($"{nombre} se defiende levantando su escudo.");
    }
}