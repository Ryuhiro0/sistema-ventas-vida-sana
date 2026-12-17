package com.vidasana.ventas.inventario;

import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Long> {

    @EntityGraph(attributePaths = {"producto", "usuario"})
    List<MovimientoInventario> findTop100BySedeIdOrderByCreadoEnDescIdDesc(Long sedeId);
}