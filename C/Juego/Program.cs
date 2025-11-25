using System;
class Program
{
    static void Main(string[] args)
    {
        Guerrero g1 = new Guerrero("Tharos", 10, 240.5);
        Guerrero g2 = new Guerrero(); // usa valores por defecto
        Guerrero g3 = new Guerrero(g1); // copia

        g1.Atacar();
        g1.UsarHabilidadEspecial();
        g1.Defender();
    }
}