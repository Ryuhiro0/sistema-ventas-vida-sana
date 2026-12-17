package com.vidasana.ventas.inventario;

import com.vidasana.ventas.producto.Producto;
import com.vidasana.ventas.sede.Sede;
import jakarta.persistence.*;

@Entity
@Table(name = "inventario")
public class Inventario {

    @EmbeddedId
    private InventarioId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sede_id", insertable = false, updatable = false)
    private Sede sede;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", insertable = false, updatable = false)
    private Producto producto;

    @Column(nullable = false)
    private int cantidad;

    @Column(name = "stock_minimo", nullable = false)
    private int stockMinimo;

    protected Inventario() {
    }

    public InventarioId getId() {
        return id;
    }

    public Sede getSede() {
        return sede;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public boolean isBajo() {
        return cantidad <= stockMinimo;
    }
}