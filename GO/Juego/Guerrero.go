type Guerrero struct {
	Personaje
}

// Constructor con parámetros
func NuevoGuerrero(nombre string, nivel int, poder float64) Guerrero {
	return Guerrero{
		Personaje: Personaje{
			Nombre: nombre,
			Nivel:  nivel,
			Poder:  poder,
		},
	}
}

// Constructor sin parámetros
func NuevoGuerreroDefault() Guerrero {
	return Guerrero{
		Personaje: Personaje{
			Nombre: "Aldur",
			Nivel:  1,
			Poder:  50.0,
		},
	}
}

// Constructor copia
func CopiarGuerrero(g Guerrero) Guerrero {
	return Guerrero{
		Personaje: Personaje{
			Nombre: g.Nombre,
			Nivel:  g.Nivel,
			Poder:  g.Poder,
		},
	}
}


func (g Guerrero) Atacar() {
	fmt.Printf("%s ataca con %.1f puntos de poder.\n", g.Nombre, g.Poder)
}

func (g Guerrero) UsarHabilidadEspecial() {
	fmt.Printf("%s usa su habilidad especial: Golpe Berserker.\n", g.Nombre)
}

func (g Guerrero) Defender() {
	fmt.Printf("%s se defiende levantando su escudo.\n", g.Nombre)
}