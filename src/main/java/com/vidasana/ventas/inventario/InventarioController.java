package com.vidasana.ventas.inventario;

import com.vidasana.ventas.comun.UsuarioSesion;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioService service;

    public InventarioController(InventarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<InventarioResponse> listar(@RequestParam(required = false) Long sedeId,
                                           @AuthenticationPrincipal Jwt jwt) {
        return service.listar(UsuarioSesion.de(jwt), sedeId);
    }

    @GetMapping("/alertas")
    public List<InventarioResponse> alertas(@AuthenticationPrincipal Jwt jwt) {
        return service.alertas(UsuarioSesion.de(jwt));
    }

    @PostMapping("/entradas")
    @ResponseStatus(HttpStatus.CREATED)
    public InventarioResponse registrarEntrada(@Valid @RequestBody EntradaRequest req,
                                               @AuthenticationPrincipal Jwt jwt) {
        return service.registrarEntrada(UsuarioSesion.de(jwt), req);
    }

    @PutMapping("/stock-minimo")
    public InventarioResponse cambiarStockMinimo(@Valid @RequestBody StockMinimoRequest req,
                                                 @AuthenticationPrincipal Jwt jwt) {
        return service.cambiarStockMinimo(UsuarioSesion.de(jwt), req);
    }

    @GetMapping("/movimientos")
    public List<MovimientoResponse> movimientos(@RequestParam(required = false) Long sedeId,
                                                @AuthenticationPrincipal Jwt jwt) {
        return service.movimientos(UsuarioSesion.de(jwt), sedeId);
    }
}