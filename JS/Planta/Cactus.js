class Cactus{

    constructor(nombre,altura){ 
    super(nombre,altura)

      if (this.regar === Regable.prototype.crecer) { 
      throw new Error("La clase Facebook debe implementar todos los métodos de Publicacion.")
    }
    }

    crecer(){
        console.log("esta creciendo")
    }

    regar(){
    console.log("regando")
    }

}