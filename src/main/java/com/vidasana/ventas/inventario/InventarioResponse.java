package com.vidasana.ventas.inventario;

public record InventarioResponse(
        Long sedeId,
        String sedeNombre,
        Long productoId,
        String productoNombre,
        int cantidad,
        int stockMinimo,
        boolean bajo
) {

    public static InventarioResponse de(Inventario i) {
        return new InventarioResponse(
                i.getSede().getId(), i.getSede().getNombre(),
                i.getProducto().getId(), i.getProducto().getNombre(),
                i.getCantidad(), i.getStockMinimo(), i.isBajo());
    }
}