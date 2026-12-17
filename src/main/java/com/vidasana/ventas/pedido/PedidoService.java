package com.vidasana.ventas.pedido;

import com.vidasana.ventas.comun.UsuarioSesion;
import com.vidasana.ventas.inventario.InventarioService;
import com.vidasana.ventas.inventario.TipoMovimiento;
import com.vidasana.ventas.producto.Producto;
import com.vidasana.ventas.producto.ProductoRepository;
import com.vidasana.ventas.sede.Sede;
import com.vidasana.ventas.sede.SedeRepository;
import com.vidasana.ventas.usuario.UsuarioRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PedidoService {

    private final PedidoRepository repo;
    private final SedeRepository sedes;
    private final ProductoRepository productos;
    private final UsuarioRepository usuarios;
    private final InventarioService inventario;

    public PedidoService(PedidoRepository repo, SedeRepository sedes, ProductoRepository productos,
                         UsuarioRepository usuarios, InventarioService inventario) {
        this.repo = repo;
        this.sedes = sedes;
        this.productos = productos;
        this.usuarios = usuarios;
        this.inventario = inventario;
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listar(UsuarioSesion usuario, Long sedeId, EstadoPedido estado) {
        Long filtroSede = usuario.esAdmin() ? sedeId : usuario.resolverSede(sedeId);
        return repo.buscar(filtroSede, estado).stream()
                .map(PedidoResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public PedidoResponse obtener(Long id, UsuarioSesion usuario) {
        return PedidoResponse.de(buscarConAcceso(id, usuario));
    }

    @Transactional
    public PedidoResponse crear(UsuarioSesion usuario, PedidoRequest req) {
        Long sedeId = usuario.resolverSede(req.sedeId());
        Sede sede = sedes.findById(sedeId)
                .filter(Sede::isActivo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "La sede no existe o está desactivada"));

        Set<Long> vistos = new HashSet<>();
        for (PedidoLineaRequest linea : req.productos()) {
            if (!vistos.add(linea.productoId())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Un producto aparece repetido en el pedido");
            }
        }

        Map<Long, Producto> encontrados = productos.findAllById(vistos).stream()
                .filter(Producto::isActivo)
                .collect(Collectors.toMap(Producto::getId, Function.identity()));
        if (encontrados.size() != vistos.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Algún producto no existe o está desactivado");
        }

        Pedido pedido = new Pedido(sede, usuarios.getReferenceById(usuario.id()), req.nota());
        for (PedidoLineaRequest linea : req.productos()) {
            pedido.agregarProducto(encontrados.get(linea.productoId()), linea.cantidad());
        }
        return PedidoResponse.de(repo.save(pedido));
    }

    @Transactional
    public PedidoResponse aprobar(Long id, UsuarioSesion usuario) {
        Pedido p = buscarConAcceso(id, usuario);
        validarCambio(p, EstadoPedido.APROBADO);
        p.cambiarEstado(EstadoPedido.APROBADO);
        return PedidoResponse.de(p);
    }

    @Transactional
    public PedidoResponse rechazar(Long id, UsuarioSesion usuario, String motivo) {
        Pedido p = buscarConAcceso(id, usuario);
        validarCambio(p, EstadoPedido.RECHAZADO);
        p.rechazar(motivo.trim());
        return PedidoResponse.de(p);
    }

    @Transactional
    public PedidoResponse enviar(Long id, UsuarioSesion usuario) {
        Pedido p = buscarConAcceso(id, usuario);
        validarCambio(p, EstadoPedido.ENVIADO);
        p.cambiarEstado(EstadoPedido.ENVIADO);
        return PedidoResponse.de(p);
    }

    @Transactional
    public PedidoResponse cancelar(Long id, UsuarioSesion usuario) {
        Pedido p = buscarConAcceso(id, usuario);
        validarCambio(p, EstadoPedido.CANCELADO);
        p.cambiarEstado(EstadoPedido.CANCELADO);
        return PedidoResponse.de(p);
    }

    @Transactional
    public PedidoResponse recibir(Long id, UsuarioSesion usuario) {
        Pedido p = buscarConAcceso(id, usuario);
        validarCambio(p, EstadoPedido.RECIBIDO);
        p.cambiarEstado(EstadoPedido.RECIBIDO);

        Long sedeId = p.getSede().getId();
        for (PedidoDetalle d : p.getDetalles()) {
            inventario.registrarMovimiento(sedeId, d.getProducto().getId(), TipoMovimiento.ENTRADA,
                    d.getCantidad(), "Pedido #" + p.getId(), usuario.id());
        }
        return PedidoResponse.de(p);
    }

    private Pedido buscarConAcceso(Long id, UsuarioSesion usuario) {
        Pedido p = repo.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado"));
        if (!usuario.esAdmin() && !p.getSede().getId().equals(usuario.sedeId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado");
        }
        return p;
    }

    private void validarCambio(Pedido p, EstadoPedido nuevo) {
        if (!p.getEstado().puedeCambiarA(nuevo)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un pedido " + p.getEstado() + " no puede pasar a " + nuevo);
        }
    }
}