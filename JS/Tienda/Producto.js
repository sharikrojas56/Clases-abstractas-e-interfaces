class Producto {
constructor(nombre, precio) {
if (new.target === Producto) {
throw new Error('Producto es una clase abstracta y no puede ser instanciada directamente');
}
this.nombre = nombre;
this.precio = precio;
}


mostrarInfo() {
throw new Error('El método mostrarInfo() debe ser implementado');
}
}