using System;
class Program
{
    static void Main(string[] args)
    {
        Facebook facebook = new Facebook("sharik", new DateTime(2025, 2, 11));

        facebook.IniciarSesion();
        facebook.PublicarFotos();
        facebook.PublicarHistoria();
    }
}