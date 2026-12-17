package com.vidasana.ventas.comun;

import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.server.ResponseStatusException;

public record UsuarioSesion(Long id, String rol, Long sedeId) {

    public static UsuarioSesion de(Jwt jwt) {
        Object sede = jwt.getClaim("sedeId");
        Long sedeId = sede == null ? null : ((Number) sede).longValue();
        return new UsuarioSesion(Long.valueOf(jwt.getSubject()), jwt.getClaimAsString("rol"), sedeId);
    }

    public boolean esAdmin() {
        return "ADMIN".equals(rol);
    }

    public Long resolverSede(Long sedeSolicitada) {
        if (esAdmin()) {
            if (sedeSolicitada == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar la sede");
            }
            return sedeSolicitada;
        }
        if (sedeSolicitada != null && !sedeSolicitada.equals(sedeId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo puede consultar la información de su sede");
        }
        return sedeId;
    }
}