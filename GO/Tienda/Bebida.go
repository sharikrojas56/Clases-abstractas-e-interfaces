type Bebida struct {
	Producto
}

// Constructor con parámetros
func NuevaBebida(nombre string, precio float64) Bebida {
	return Bebida{
		Producto: Producto{
			Nombre: nombre,
			Precio: precio,
		},
	}
}

// Constructor sin parámetros
func NuevaBebidaDefault() Bebida {
	return Bebida{
		Producto: Producto{
			Nombre: "Sin nombre",
			Precio: 0.0,
		},
	}
}

// Constructor copia
func CopiarBebida(b Bebida) Bebida {
	return Bebida{
		Producto: Producto{
			Nombre: b.Nombre,
			Precio: b.Precio,
		},
	}
}

// Método mostrarInfo()
func (b Bebida) MostrarInfo() {
	fmt.Printf("Bebida: %s - Precio: $%.2f\n", b.Nombre, b.Precio)
}

// Implementación de la interfaz Venta
func (b Bebida) Vender() {
	fmt.Printf("Vendiendo la bebida %s\n", b.Nombre)
}
