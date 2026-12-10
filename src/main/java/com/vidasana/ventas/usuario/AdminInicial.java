package com.vidasana.ventas.usuario;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInicial implements CommandLineRunner {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;
    private final String email;
    private final String password;

    public AdminInicial(UsuarioRepository repo,
                        PasswordEncoder encoder,
                        @Value("${app.admin.email}") String email,
                        @Value("${app.admin.password}") String password) {
        this.repo = repo;
        this.encoder = encoder;
        this.email = email;
        this.password = password;
    }

    @Override
    public void run(String... args) {
        if (repo.existsByRol(Rol.ADMIN)) {
            return;
        }
        Usuario admin = new Usuario("Administrador", email, encoder.encode(password), Rol.ADMIN, null);
        repo.save(admin);
    }
}