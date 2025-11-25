import Personaje from "./Personaje";
import Personaje from "./Personaje";

class Guerrero extends Personaje{
    constructor(nombre,nivel,poder){
        super(nombre,nivel,poder);

        
    if (this.usarHabilidad === Guerrero.prototype.usarHabilidad ||
        this.defender === Guerrero.prototype.defender){
      throw new Error("esta clase debe implementar todos los métodos de Habilidades.");
    }
    }

    Atacar(){
        console.log("Atacando");
    }
    usarHabilidad(){
        console.log("Esta usando la habilidad")
    }
    defender(){
        console.log("Esta defendiendo")
    }
}

export default Guerrero;