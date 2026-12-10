package com.vidasana.ventas.producto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProductoRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre admite máximo 80 caracteres")
        String nombre,

        @Size(max = 255, message = "La URL admite máximo 255 caracteres")
        String fotoUrl
) {
}