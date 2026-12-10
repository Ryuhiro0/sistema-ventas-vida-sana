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
}