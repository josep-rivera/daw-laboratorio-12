package com.rivera.daw_12.config;

import com.rivera.daw_12.entity.Usuario;
import com.rivera.daw_12.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Crear usuarios por defecto si no existen
        crearUsuarioSiNoExiste("admin", "admin123", "ADMIN");
        crearUsuarioSiNoExiste("mozo1", "mozo123", "MOZO");
        crearUsuarioSiNoExiste("cajero1", "cajero123", "CAJERO");
        crearUsuarioSiNoExiste("cocinero1", "cocinero123", "COCINERO");
    }

    private void crearUsuarioSiNoExiste(String nombreUsuario, String password, String rol) {
        if (!usuarioRepository.existsByNombreUsuario(nombreUsuario)) {
            Usuario usuario = new Usuario();
            usuario.setNombreUsuario(nombreUsuario);
            usuario.setContrasena(passwordEncoder.encode(password));
            usuario.setRol(rol);
            usuario.setEstado(true);
            usuarioRepository.save(usuario);
            System.out.println("✓ Usuario creado: " + nombreUsuario + " (password: " + password + ")");
        }
    }
}