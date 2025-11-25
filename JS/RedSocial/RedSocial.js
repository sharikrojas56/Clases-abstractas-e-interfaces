// Clase abstracta RedSocial
class RedSocial {
  constructor(usuario, fechaCreacion) {
    if (new.target === RedSocial) {
      throw new Error("RedSocial es una clase abstracta y no puede ser instanciada directamente.");
    }

    this.usuario = usuario;
    this.fechaCreacion = fechaCreacion; 
  }

  iniciarSesion() {
    throw new Error("El método iniciarSesion() debe ser implementado por la subclase.");
  }
}

export default RedSocial;
