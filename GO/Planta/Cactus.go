type Cactus struct {
	Planta
}

// Constructor con parámetros
func NuevoCactus(nombre string, altura float32) Cactus {
	return Cactus{
		Planta: Planta{
			Nombre: nombre,
			Altura: altura,
		},
	}
}

// Constructor sin parámetros
func NuevoCactusDefault() Cactus {
	return Cactus{
		Planta: Planta{
			Nombre: "Sin nombre",
			Altura: 0.0,
		},
	}
}

// Constructor copia
func CopiarCactus(c Cactus) Cactus {
	return Cactus{
		Planta: Planta{
			Nombre: c.Nombre,
			Altura: c.Altura,
		},
	}
}

// Método crecer()
func (c Cactus) Crecer() {
	fmt.Printf("%s está creciendo lentamente...\n", c.Nombre)
}

// Implementación del método de la interfaz Regable
func (c Cactus) Regar() {
	fmt.Printf("%s se riega muy poco porque es un cactus.\n", c.Nombre)
}
