package com.vidasana.ventas.auth;

import com.vidasana.ventas.usuario.Usuario;
import com.vidasana.ventas.usuario.UsuarioRepository;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final JwtEncoder jwtEncoder;
    private final long horas;

    public AuthService(UsuarioRepository usuarios,
                       PasswordEncoder encoder,
                       JwtEncoder jwtEncoder,
                       @Value("${app.jwt.horas}") long horas) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.jwtEncoder = jwtEncoder;
        this.horas = horas;
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest req) {
        Usuario u = usuarios.findByEmailIgnoreCase(req.email().trim())
                .filter(Usuario::isActivo)
                .filter(x -> encoder.matches(req.password(), x.getPasswordHash()))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos"));

        Long sedeId = u.getSede() != null ? u.getSede().getId() : null;
        Instant ahora = Instant.now();
        Instant vence = ahora.plus(horas, ChronoUnit.HOURS);

        JwtClaimsSet.Builder claims = JwtClaimsSet.builder()
                .issuer("sistema-ventas")
                .subject(u.getId().toString())
                .issuedAt(ahora)
                .expiresAt(vence)
                .claim("nombre", u.getNombre())
                .claim("rol", u.getRol().name());
        if (sedeId != null) {
            claims.claim("sedeId", sedeId);
        }

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims.build())).getTokenValue();

        return new LoginResponse(token, horas * 3600, u.getId(), u.getNombre(), u.getRol().name(), sedeId);
    }
}