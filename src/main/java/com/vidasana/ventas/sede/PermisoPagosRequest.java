package com.vidasana.ventas.sede;

import jakarta.validation.constraints.NotNull;

public record PermisoPagosRequest(
        @NotNull(message = "Debe indicar si el permiso queda activo o no")
        Boolean permitido
) {
}