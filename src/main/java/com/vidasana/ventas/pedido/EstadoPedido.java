package com.vidasana.ventas.pedido;

public enum EstadoPedido {
    PENDIENTE,
    APROBADO,
    ENVIADO,
    RECIBIDO,
    RECHAZADO,
    CANCELADO;

    public boolean puedeCambiarA(EstadoPedido nuevo) {
        return switch (this) {
            case PENDIENTE -> nuevo == APROBADO || nuevo == RECHAZADO || nuevo == CANCELADO;
            case APROBADO -> nuevo == ENVIADO || nuevo == RECHAZADO;
            case ENVIADO -> nuevo == RECIBIDO;
            default -> false;
        };
    }
}