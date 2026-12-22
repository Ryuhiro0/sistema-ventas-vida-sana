package com.vidasana.ventas.producto;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findAllByOrderByNombreAsc();

    boolean existsByNombreIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);

    @Modifying
    @Query(value = "INSERT INTO inventario (sede_id, producto_id) SELECT s.id, :productoId FROM sede s",
           nativeQuery = true)
    void crearInventario(@Param("productoId") Long productoId);
    
    // true si el producto ya tiene historial: movimientos, pedidos o unidades en alguna sede
    @Query(value = """
            SELECT EXISTS (SELECT 1 FROM movimiento_inventario WHERE producto_id = :id)
                OR EXISTS (SELECT 1 FROM pedido_detalle WHERE producto_id = :id)
                OR EXISTS (SELECT 1 FROM inventario WHERE producto_id = :id AND cantidad <> 0)
            """, nativeQuery = true)
    boolean estaEnUso(@Param("id") Long id);

    @Modifying
    @Query(value = "DELETE FROM inventario WHERE producto_id = :id", nativeQuery = true)
    void borrarInventario(@Param("id") Long id);
}