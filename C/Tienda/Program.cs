using System;
class Program
{
    static void Main(string[] args)
    {
        Bebida b = new Bebida("Coca Cola", 3500);

        b.MostrarInfo();
        b.Vender();
    }
}
