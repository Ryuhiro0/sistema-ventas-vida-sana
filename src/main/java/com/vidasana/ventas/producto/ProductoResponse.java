package com.vidasana.ventas.producto;

public record ProductoResponse(Long id, String nombre, String fotoUrl, boolean activo) {

    public static ProductoResponse de(Producto p) {
        return new ProductoResponse(p.getId(), p.getNombre(), p.getFotoUrl(), p.isActivo());
    }
}