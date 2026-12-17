package com.vidasana.ventas.inventario;

import com.vidasana.ventas.comun.UsuarioSesion;
import com.vidasana.ventas.producto.Producto;
import com.vidasana.ventas.producto.ProductoRepository;
import com.vidasana.ventas.sede.SedeRepository;
import com.vidasana.ventas.usuario.UsuarioRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class InventarioService {

    private final InventarioRepository repo;
    private final MovimientoInventarioRepository movimientos;
    private final SedeRepository sedes;
    private final ProductoRepository productos;
    private final UsuarioRepository usuarios;

    public InventarioService(InventarioRepository repo,
                             MovimientoInventarioRepository movimientos,
                             SedeRepository sedes,
                             ProductoRepository productos,
                             UsuarioRepository usuarios) {
        this.repo = repo;
        this.movimientos = movimientos;
        this.sedes = sedes;
        this.productos = productos;
        this.usuarios = usuarios;
    }

    @Transactional(readOnly = true)
    public List<InventarioResponse> listar(UsuarioSesion usuario, Long sedeId) {
        Long sede = usuario.resolverSede(sedeId);
        return repo.listarPorSede(sede).stream()
                .map(InventarioResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<InventarioResponse> alertas(UsuarioSesion usuario) {
        List<Inventario> filas = usuario.esAdmin()
                ? repo.bajoStock()
                : repo.bajoStockPorSede(usuario.sedeId());
        return filas.stream()
                .map(InventarioResponse::de)
                .toList();
    }

    @Transactional
    public InventarioResponse registrarEntrada(UsuarioSesion usuario, EntradaRequest req) {
        Long sede = usuario.resolverSede(req.sedeId());
        productos.findById(req.productoId())
                .filter(Producto::isActivo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "El producto no existe o está desactivado"));

        registrarMovimiento(sede, req.productoId(), TipoMovimiento.ENTRADA,
                req.cantidad(), req.nota(), usuario.id());

        return InventarioResponse.de(buscar(sede, req.productoId()));
    }

    @Transactional
    public InventarioResponse cambiarStockMinimo(UsuarioSesion usuario, StockMinimoRequest req) {
        Long sede = usuario.resolverSede(req.sedeId());
        if (repo.cambiarStockMinimo(sede, req.productoId(), req.stockMinimo()) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El producto no existe en el inventario de la sede");
        }
        return InventarioResponse.de(buscar(sede, req.productoId()));
    }

    @Transactional(readOnly = true)
    public List<MovimientoResponse> movimientos(UsuarioSesion usuario, Long sedeId) {
        Long sede = usuario.resolverSede(sedeId);
        return movimientos.findTop100BySedeIdOrderByCreadoEnDescIdDesc(sede).stream()
                .map(MovimientoResponse::de)
                .toList();
    }

    /**
     * Cambia el inventario y deja el registro en el historial.
     * cantidad positiva = entra mercancía; negativa = sale.
     * Lo usarán también las ventas y las devoluciones.
     */
    @Transactional
    public int registrarMovimiento(Long sedeId, Long productoId, TipoMovimiento tipo,
                                   int cantidad, String nota, Long usuarioId) {
        if (repo.ajustarCantidad(sedeId, productoId, cantidad) == 0) {
            if (!repo.existsById(new InventarioId(sedeId, productoId))) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El producto no existe en el inventario de la sede");
            }
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No hay unidades suficientes en el inventario");
        }
        int saldo = buscar(sedeId, productoId).getCantidad();
        movimientos.save(new MovimientoInventario(
                sedes.getReferenceById(sedeId),
                productos.getReferenceById(productoId),
                usuarios.getReferenceById(usuarioId),
                tipo, cantidad, saldo, nota));
        return saldo;
    }

    private Inventario buscar(Long sedeId, Long productoId) {
        return repo.findById(new InventarioId(sedeId, productoId))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "El producto no existe en el inventario de la sede"));
    }
}