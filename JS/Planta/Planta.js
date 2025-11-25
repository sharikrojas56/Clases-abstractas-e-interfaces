class Planta{
    constructor(nombre,altura){
        if (new.target === Planta){
            throw new Error("Planta es una clase abstracta");
        }

        this.nombre=nombre;
        this.altura=altura;
    }

    crecer(){
        throw new Error("Metodo abstracto")
    }
}

export default Planta;