package com.vidasana.ventas.pedido;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    @Query("""
            SELECT DISTINCT p FROM Pedido p
            JOIN FETCH p.sede s
            JOIN FETCH p.creadoPor
            LEFT JOIN FETCH p.detalles d
            LEFT JOIN FETCH d.producto
            WHERE (:sedeId IS NULL OR s.id = :sedeId)
              AND (:estado IS NULL OR p.estado = :estado)
            ORDER BY p.creadoEn DESC, p.id DESC
            """)
    List<Pedido> buscar(@Param("sedeId") Long sedeId, @Param("estado") EstadoPedido estado);

    @Query("""
            SELECT p FROM Pedido p
            JOIN FETCH p.sede
            JOIN FETCH p.creadoPor
            LEFT JOIN FETCH p.detalles d
            LEFT JOIN FETCH d.producto
            WHERE p.id = :id
            """)
    Optional<Pedido> buscarPorId(@Param("id") Long id);
}