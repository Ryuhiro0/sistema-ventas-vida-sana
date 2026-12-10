package com.vidasana.ventas.sede;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SedeRepository extends JpaRepository<Sede, Long> {

    List<Sede> findAllByOrderByNombreAsc();

    boolean existsByNombreIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);

    @Modifying
    @Query(value = "INSERT INTO inventario (sede_id, producto_id) SELECT :sedeId, p.id FROM producto p",
           nativeQuery = true)
    void crearInventario(@Param("sedeId") Long sedeId);
}
