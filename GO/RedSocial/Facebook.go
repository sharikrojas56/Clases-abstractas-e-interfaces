type Facebook struct {
	RedSocial
}

// Constructor con parámetros
func NuevoFacebook(usuario string, fechaCreacion time.Time) Facebook {
	return Facebook{
		RedSocial: RedSocial{
			Usuario:       usuario,
			FechaCreacion: fechaCreacion,
		},
	}
}

// Constructor sin parámetros
func NuevoFacebookDefault() Facebook {
	return Facebook{
		RedSocial: RedSocial{
			Usuario:       "Facebook",
			FechaCreacion: time.Date(2025, 11, 22, 0, 0, 0, 0, time.UTC),
		},
	}
}

// Constructor copia
func CopiarFacebook(f Facebook) Facebook {
	return Facebook{
		RedSocial: RedSocial{
			Usuario:       f.Usuario,
			FechaCreacion: f.FechaCreacion,
		},
	}
}