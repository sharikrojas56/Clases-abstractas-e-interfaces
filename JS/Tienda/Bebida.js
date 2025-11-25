class Bebida extends Producto {
constructor(nombre, precio) {
super(nombre, precio);
}


mostrarInfo() {
console.log(`Bebida: ${this.nombre} - Precio: $${this.precio}`);
}


vender() {
console.log(`Vendiendo la bebida ${this.nombre}`);
}
}