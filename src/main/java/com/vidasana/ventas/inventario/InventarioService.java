package com.vidasana.ventas.inventario;

import com.vidasana.ventas.comun.UsuarioSesion;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventarioService {

    private final InventarioRepository repo;

    public InventarioService(InventarioRepository repo) {
        this.repo = repo;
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
}