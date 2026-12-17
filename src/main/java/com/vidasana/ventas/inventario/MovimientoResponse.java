package com.vidasana.ventas.inventario;

import java.time.LocalDateTime;

public record MovimientoResponse(
        Long id,
        String productoNombre,
        TipoMovimiento tipo,
        int cantidad,
        int saldo,
        String nota,
        String usuarioNombre,
        LocalDateTime fecha
) {

    public static MovimientoResponse de(MovimientoInventario m) {
        return new MovimientoResponse(m.getId(), m.getProducto().getNombre(), m.getTipo(),
                m.getCantidad(), m.getSaldo(), m.getNota(), m.getUsuario().getNombre(), m.getCreadoEn());
    }
}