package com.vidasana.ventas.pedido;

import java.time.LocalDateTime;
import java.util.List;

public record PedidoResponse(
        Long id,
        Long sedeId,
        String sedeNombre,
        EstadoPedido estado,
        String nota,
        String motivoRechazo,
        String creadoPor,
        LocalDateTime creadoEn,
        LocalDateTime actualizadoEn,
        int totalUnidades,
        List<PedidoLineaResponse> productos
) {

    public static PedidoResponse de(Pedido p) {
        List<PedidoLineaResponse> lineas = p.getDetalles().stream()
                .map(PedidoLineaResponse::de)
                .toList();
        int total = lineas.stream().mapToInt(PedidoLineaResponse::cantidad).sum();
        return new PedidoResponse(p.getId(), p.getSede().getId(), p.getSede().getNombre(),
                p.getEstado(), p.getNota(), p.getMotivoRechazo(), p.getCreadoPor().getNombre(),
                p.getCreadoEn(), p.getActualizadoEn(), total, lineas);
    }
}