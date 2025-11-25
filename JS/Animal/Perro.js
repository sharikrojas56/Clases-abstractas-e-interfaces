import Animal from "./Animal.js";
import Veterinaria from "./Veterinaria.js";

class perro extends Animal{
    constructor(nombre,fechaNacimiento){
        super(usuario,fechaNacimiento);

        if (this.Vacunar === Veterinaria.prototype.Vacunar ||
        this.Alimentar === Veterinaria.prototype.Alimentar) {
      throw new Error("La clase Facebook debe implementar todos los métodos de Publicacion.");
    }
    }

    hacerSonido(){
        console.log("Guau Guau")
    };
    
    Vacunar(){
        console.log("Se ha vacunado")
    };

    Alimentar(){
        console.log("Se esta alimentando")
    }

}

export default perro;