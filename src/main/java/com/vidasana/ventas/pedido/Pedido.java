package com.vidasana.ventas.pedido;

import com.vidasana.ventas.producto.Producto;
import com.vidasana.ventas.sede.Sede;
import com.vidasana.ventas.usuario.Usuario;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sede_id")
    private Sede sede;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoPedido estado = EstadoPedido.PENDIENTE;

    @Column(length = 300)
    private String nota;

    @Column(name = "motivo_rechazo", length = 300)
    private String motivoRechazo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "creado_por")
    private Usuario creadoPor;

    @Column(name = "creado_en", nullable = false, updatable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();

    @Column(name = "actualizado_en", nullable = false)
    private LocalDateTime actualizadoEn = LocalDateTime.now();

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PedidoDetalle> detalles = new ArrayList<>();

    protected Pedido() {
    }

    public Pedido(Sede sede, Usuario creadoPor, String nota) {
        this.sede = sede;
        this.creadoPor = creadoPor;
        this.nota = nota;
    }

    public void agregarProducto(Producto producto, int cantidad) {
        detalles.add(new PedidoDetalle(this, producto, cantidad));
    }

    public void cambiarEstado(EstadoPedido nuevo) {
        this.estado = nuevo;
        this.actualizadoEn = LocalDateTime.now();
    }

    public void rechazar(String motivo) {
        cambiarEstado(EstadoPedido.RECHAZADO);
        this.motivoRechazo = motivo;
    }

    public Long getId() {
        return id;
    }

    public Sede getSede() {
        return sede;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public String getNota() {
        return nota;
    }

    public String getMotivoRechazo() {
        return motivoRechazo;
    }

    public Usuario getCreadoPor() {
        return creadoPor;
    }

    public LocalDateTime getCreadoEn() {
        return creadoEn;
    }

    public LocalDateTime getActualizadoEn() {
        return actualizadoEn;
    }

    public List<PedidoDetalle> getDetalles() {
        return detalles;
    }
}