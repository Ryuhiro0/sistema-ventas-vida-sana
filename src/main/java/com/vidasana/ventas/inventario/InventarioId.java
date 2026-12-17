package com.vidasana.ventas.inventario;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public record InventarioId(
        @Column(name = "sede_id") Long sedeId,
        @Column(name = "producto_id") Long productoId
) implements Serializable {
}