package com.vidasana.ventas.inventario;

import com.vidasana.ventas.producto.Producto;
import com.vidasana.ventas.sede.Sede;
import com.vidasana.ventas.usuario.Usuario;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimiento_inventario")
public class MovimientoInventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sede_id")
    private Sede sede;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "producto_id")
    private Producto producto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoMovimiento tipo;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false)
    private int saldo;

    @Column(length = 200)
    private String nota;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Column(name = "creado_en", insertable = false, updatable = false)
    private LocalDateTime creadoEn;

    protected MovimientoInventario() {
    }

    public MovimientoInventario(Sede sede, Producto producto, Usuario usuario,
                                TipoMovimiento tipo, int cantidad, int saldo, String nota) {
        this.sede = sede;
        this.producto = producto;
        this.usuario = usuario;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.saldo = saldo;
        this.nota = nota;
    }

    public Long getId() {
        return id;
    }

    public Sede getSede() {
        return sede;
    }

    public Producto getProducto() {
        return producto;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public TipoMovimiento getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getSaldo() {
        return saldo;
    }

    public String getNota() {
        return nota;
    }

    public LocalDateTime getCreadoEn() {
        return creadoEn;
    }
}