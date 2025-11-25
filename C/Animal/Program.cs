using System;
class Program
{
    static void Main(string[] args)
    {
        Perro perro = new Perro("mono", new DateTime(2021, 8, 12));

        perro.HacerSonido();
        perro.Vacunar();
        perro.Alimentar();
    }
}