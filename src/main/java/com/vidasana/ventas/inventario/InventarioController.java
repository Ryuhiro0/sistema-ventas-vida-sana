package com.vidasana.ventas.inventario;

import com.vidasana.ventas.comun.UsuarioSesion;
import java.util.List;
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
}
