package com.vidasana.ventas.pedido;

public record PedidoLineaResponse(Long productoId, String productoNombre, int cantidad) {

    public static PedidoLineaResponse de(PedidoDetalle d) {
        return new PedidoLineaResponse(d.getProducto().getId(), d.getProducto().getNombre(), d.getCantidad());
    }
}