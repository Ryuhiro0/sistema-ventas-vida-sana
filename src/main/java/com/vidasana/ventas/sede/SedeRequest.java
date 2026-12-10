package com.vidasana.ventas.sede;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SedeRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre admite máximo 80 caracteres")
        String nombre,

        @NotBlank(message = "La ciudad es obligatoria")
        @Size(max = 80, message = "La ciudad admite máximo 80 caracteres")
        String ciudad,

        @Size(max = 150, message = "La dirección admite máximo 150 caracteres")
        String direccion,

        @Size(max = 20, message = "El teléfono admite máximo 20 caracteres")
        String telefono
) {
}