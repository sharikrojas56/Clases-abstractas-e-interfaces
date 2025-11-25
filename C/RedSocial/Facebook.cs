using System;

class Facebook : RedSocial, IPublicacion
{
    // Constructor con parámetros
    public Facebook(string usuario, DateTime fechaCreacion)
    {
        this.usuario = usuario;
        this.fechaCreacion = fechaCreacion;
    }

    // Constructor sin parámetros
    public Facebook()
    {
        this.usuario = "Facebook";
        this.fechaCreacion = new DateTime(2025, 11, 22);
    }

    // Constructor copia
    public Facebook(Facebook facebook)
    {
        this.usuario = facebook.usuario;
        this.fechaCreacion = facebook.fechaCreacion;
    }

    public override void IniciarSesion()
    {
        Console.WriteLine("Se inició sesión en Facebook");
    }

    public void PublicarFotos()
    {
        Console.WriteLine("Se publicaron las fotos");
    }

    public void PublicarHistoria()
    {
        Console.WriteLine("Se publicó la historia");
    }

    ~Facebook()
    {
        Console.WriteLine("El objeto ha sido destruido");
    }
}


