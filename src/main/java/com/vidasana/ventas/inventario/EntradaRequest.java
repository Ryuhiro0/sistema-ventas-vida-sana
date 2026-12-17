package com.vidasana.ventas.inventario;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EntradaRequest(
        Long sedeId,

        @NotNull(message = "El producto es obligatorio")
        Long productoId,

        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad debe ser al menos 1")
        @Max(value = 10000, message = "La cantidad no puede pasar de 10.000")
        Integer cantidad,

        @Size(max = 200, message = "La nota admite máximo 200 caracteres")
        String nota
) {
}