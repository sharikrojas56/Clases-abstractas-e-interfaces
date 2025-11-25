using System;

class Perro : Animal, IVeterinaria
{
    // Constructor con parámetros
    public Perro(string nombre, DateTime fechaNacimiento)
    {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
    }

    // Constructor sin parámetros
    public Perro()
    {
        this.nombre = "Firulais";
        this.fechaNacimiento = new DateTime(2020, 1, 15);
    }

    // Constructor copia
    public Perro(Perro p)
    {
        this.nombre = p.nombre;
        this.fechaNacimiento = p.fechaNacimiento;
    }

    public override void HacerSonido()
    {
        Console.WriteLine("Guau guau");
    }

    public void Vacunar()
    {
        Console.WriteLine("Se aplicó la vacuna al perro.");
    }

    public void Alimentar()
    {
        Console.WriteLine("El perro está comiendo");
    }
}


