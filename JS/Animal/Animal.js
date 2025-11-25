class Animal{ 
    constructor(nombre,fechaNacimiento){
        if (new.target === Animal) {
      throw new Error("Animal es una clase abstracta");
    }
      this.nombre=nombre;
      this.fechaNacimiento=fechaNacimiento;
    }

    hacerSonido(){
        throw new Error("Este metodo debe ser implementado por la subclase.");
    }
}

export default Animal;