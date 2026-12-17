package com.vidasana.ventas.usuario;

public record UsuarioResponse(
        Long id,
        String nombre,
        String email,
        Rol rol,
        Long sedeId,
        String sedeNombre,
        boolean activo
) {

    public static UsuarioResponse de(Usuario u) {
        Long sedeId = u.getSede() != null ? u.getSede().getId() : null;
        String sedeNombre = u.getSede() != null ? u.getSede().getNombre() : null;
        return new UsuarioResponse(u.getId(), u.getNombre(), u.getEmail(), u.getRol(),
                sedeId, sedeNombre, u.isActivo());
    }
}