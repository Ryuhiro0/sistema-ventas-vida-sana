package com.vidasana.ventas.inventario;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface InventarioRepository extends JpaRepository<Inventario, InventarioId> {

    @Query("""
            SELECT i FROM Inventario i
            JOIN FETCH i.producto p
            JOIN FETCH i.sede s
            WHERE s.id = :sedeId AND p.activo = true
            ORDER BY p.nombre
            """)
    List<Inventario> listarPorSede(@Param("sedeId") Long sedeId);

    @Query("""
            SELECT i FROM Inventario i
            JOIN FETCH i.producto p
            JOIN FETCH i.sede s
            WHERE p.activo = true AND s.activo = true AND i.cantidad <= i.stockMinimo
            ORDER BY s.nombre, p.nombre
            """)
    List<Inventario> bajoStock();

    @Query("""
            SELECT i FROM Inventario i
            JOIN FETCH i.producto p
            JOIN FETCH i.sede s
            WHERE s.id = :sedeId AND p.activo = true AND i.cantidad <= i.stockMinimo
            ORDER BY p.nombre
            """)
    List<Inventario> bajoStockPorSede(@Param("sedeId") Long sedeId);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query(value = """
            UPDATE inventario
            SET cantidad = cantidad + :delta
            WHERE sede_id = :sedeId AND producto_id = :productoId AND cantidad + :delta >= 0
            """, nativeQuery = true)
    int ajustarCantidad(@Param("sedeId") Long sedeId,
                        @Param("productoId") Long productoId,
                        @Param("delta") int delta);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query(value = """
            UPDATE inventario
            SET stock_minimo = :minimo
            WHERE sede_id = :sedeId AND producto_id = :productoId
            """, nativeQuery = true)
    int cambiarStockMinimo(@Param("sedeId") Long sedeId,
                           @Param("productoId") Long productoId,
                           @Param("minimo") int minimo);
}