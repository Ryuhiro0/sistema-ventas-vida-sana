package com.vidasana.ventas.pedido;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RechazoRequest(
        @NotBlank(message = "Debe indicar el motivo del rechazo")
        @Size(max = 300, message = "El motivo admite máximo 300 caracteres")
        String motivo
) {
}