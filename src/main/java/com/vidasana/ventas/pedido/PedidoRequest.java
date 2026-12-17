package com.vidasana.ventas.pedido;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

public record PedidoRequest(
        Long sedeId,

        @Size(max = 300, message = "La nota admite máximo 300 caracteres")
        String nota,

        @NotEmpty(message = "El pedido debe tener al menos un producto")
        List<@Valid PedidoLineaRequest> productos
) {
}