type Perro struct {
	Animal
}

// Constructor con parámetros
func NuevoPerro(nombre string, fechaNacimiento time.Time) Perro {
	return Perro{
		Animal: Animal{
			Nombre:          nombre,
			FechaNacimiento: fechaNacimiento,
		},
	}
}

// Constructor sin parámetros
func NuevoPerroDefault() Perro {
	return Perro{
		Animal: Animal{
			Nombre:          "Firulais",
			FechaNacimiento: time.Date(2020, 1, 15, 0, 0, 0, 0, time.UTC),
		},
	}
}

// Constructor copia
func CopiarPerro(p Perro) Perro {
	return Perro{
		Animal: Animal{
			Nombre:          p.Nombre,
			FechaNacimiento: p.FechaNacimiento,
		},
	}
}

// Método hacer sonido
func (p Perro) HacerSonido() {
	fmt.Println("Guau guau")
}

// Implementación de la interfaz Veterinaria
func (p Perro) Vacunar() {
	fmt.Println("Se aplicó la vacuna al perro.")
}

func (p Perro) Alimentar() {
	fmt.Println("El perro está comiendo")
}
