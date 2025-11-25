import RedSocial from "./RedSocial.js";
import Publicacion from "./Publicacion.js";

class Facebook extends RedSocial {
  constructor(usuario, fechaCreacion) {
    super(usuario, fechaCreacion);


    if (this.publicarFotos === Publicacion.prototype.publicarFotos ||
        this.publicarHistoria === Publicacion.prototype.publicarHistoria) {
      throw new Error("La clase Facebook debe implementar todos los métodos de Publicacion.");
    }
  }

  iniciarSesion() {
    console.log(`Iniciando sesión en Facebook como ${this.usuario}`);
  }

  publicarFotos() {
    console.log("Publicando fotos en Facebook...");
  }

  publicarHistoria() {
    console.log("Publicando historia en Facebook...");
  }
}

export default Facebook;
