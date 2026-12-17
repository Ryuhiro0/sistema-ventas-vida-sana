package com.vidasana.ventas.usuario;

import com.vidasana.ventas.sede.Sede;
import com.vidasana.ventas.sede.SedeRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;
    private final SedeRepository sedes;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repo, SedeRepository sedes, PasswordEncoder encoder) {
        this.repo = repo;
        this.sedes = sedes;
        this.encoder = encoder;
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listar() {
        return repo.findAll(Sort.by("nombre")).stream()
                .map(UsuarioResponse::de)
                .toList();
    }

    @Transactional
    public UsuarioResponse crear(UsuarioRequest req) {
        String email = req.email().trim().toLowerCase();
        if (repo.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un usuario con ese correo");
        }

        Sede sede = null;
        if (req.rol() == Rol.ADMIN) {
            if (req.sedeId() != null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Un administrador no pertenece a ninguna sede");
            }
        } else {
            if (req.sedeId() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe indicar la sede del usuario");
            }
            sede = sedes.findById(req.sedeId())
                    .filter(Sede::isActivo)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.BAD_REQUEST, "La sede no existe o está desactivada"));
        }

        Usuario u = new Usuario(req.nombre().trim(), email, encoder.encode(req.password()), req.rol(), sede);
        return UsuarioResponse.de(repo.save(u));
    }

    @Transactional
    public void desactivar(Long id, Long usuarioActualId) {
        if (id.equals(usuarioActualId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No puede desactivar su propio usuario");
        }
        Usuario u = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        u.setActivo(false);
    }
}