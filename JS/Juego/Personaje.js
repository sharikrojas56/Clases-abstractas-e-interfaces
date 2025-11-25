class Personaje{
    constructor(nombre,nivel,poder){ 
    if(new.target === Personaje){
        throw new Error ("Clase abstracta")        
    }

    this.nombre=nombre;
    this.nivel=nivel;
    this.poder=poder;
}

    Atacar(){
        throw new Error ("Metodo abstracto")
    }
}

export default Personaje;