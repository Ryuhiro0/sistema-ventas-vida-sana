package com.vidasana.ventas.pedido;

import com.vidasana.ventas.comun.UsuarioSesion;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping
    public List<PedidoResponse> listar(@RequestParam(required = false) Long sedeId,
                                       @RequestParam(required = false) EstadoPedido estado,
                                       @AuthenticationPrincipal Jwt jwt) {
        return service.listar(UsuarioSesion.de(jwt), sedeId, estado);
    }

    @GetMapping("/{id}")
    public PedidoResponse obtener(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return service.obtener(id, UsuarioSesion.de(jwt));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse crear(@Valid @RequestBody PedidoRequest req, @AuthenticationPrincipal Jwt jwt) {
        return service.crear(UsuarioSesion.de(jwt), req);
    }

    @PatchMapping("/{id}/aprobar")
    @PreAuthorize("hasRole('ADMIN')")
    public PedidoResponse aprobar(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return service.aprobar(id, UsuarioSesion.de(jwt));
    }

    @PatchMapping("/{id}/rechazar")
    @PreAuthorize("hasRole('ADMIN')")
    public PedidoResponse rechazar(@PathVariable Long id, @Valid @RequestBody RechazoRequest req,
                                   @AuthenticationPrincipal Jwt jwt) {
        return service.rechazar(id, UsuarioSesion.de(jwt), req.motivo());
    }

    @PatchMapping("/{id}/enviar")
    @PreAuthorize("hasRole('ADMIN')")
    public PedidoResponse enviar(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return service.enviar(id, UsuarioSesion.de(jwt));
    }

    @PatchMapping("/{id}/cancelar")
    public PedidoResponse cancelar(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return service.cancelar(id, UsuarioSesion.de(jwt));
    }

    @PatchMapping("/{id}/recibir")
    public PedidoResponse recibir(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return service.recibir(id, UsuarioSesion.de(jwt));
    }
}