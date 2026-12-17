package com.vidasana.ventas.inventario;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record StockMinimoRequest(
        Long sedeId,

        @NotNull(message = "El producto es obligatorio")
        Long productoId,

        @NotNull(message = "El stock mínimo es obligatorio")
        @Min(value = 0, message = "El stock mínimo no puede ser negativo")
        Integer stockMinimo
) {
}