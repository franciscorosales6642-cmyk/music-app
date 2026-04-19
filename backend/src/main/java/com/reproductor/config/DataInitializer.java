package com.reproductor.config;

import com.reproductor.entity.*;
import com.reproductor.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UsuarioRepository usuarioRepository;
    private final GeneroRepository generoRepository;
    private final CancionRepository cancionRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // ROLES
        if (roleRepository.count() == 0) {
            roleRepository.saveAll(List.of(
                    new Role(null, "ADMIN"),
                    new Role(null, "CLIENTE")
            ));
        }

        // GENEROS
        if (generoRepository.count() == 0) {
            Arrays.asList("Pop", "Rock", "Reggaetón", "Electrónica", "Jazz", "Clásica", "Banda", "Hip Hop", "Salsa", "Balada")
                    .forEach(nombre -> generoRepository.save(new Genero(null, nombre)));
        }

        // 🔥 ADMIN (SOLUCIÓN CLAVE)
        Role adminRole = roleRepository.findByNombre("ADMIN").orElseThrow();

        Usuario admin = usuarioRepository.findByEmail("admin@music.com")
                .orElse(null);

        if (admin == null) {
            admin = new Usuario();
        }

        admin.setNombre("Administrador");
        admin.setEmail("admin@music.com");
        admin.setPassword(passwordEncoder.encode("123456")); // 🔥 siempre se actualiza
        admin.setRole(adminRole);

        usuarioRepository.save(admin);

        // CANCIONES
        if (cancionRepository.count() == 0) {
            List<Genero> generos = generoRepository.findAll();

            cancionRepository.save(new Cancion(null, "Volar", "Artista Pop", "Sueños", "03:30",
                    "https://example.com/audio1.mp3", "https://example.com/cover1.jpg", generos.get(0)));

            cancionRepository.save(new Cancion(null, "Guitarra Azul", "Banda Rock", "Rutas", "04:05",
                    "https://example.com/audio2.mp3", "https://example.com/cover2.jpg", generos.get(1)));

            cancionRepository.save(new Cancion(null, "Perreo Total", "DJ Flow", "Noche", "03:15",
                    "https://example.com/audio3.mp3", "https://example.com/cover3.jpg", generos.get(2)));
        }
    }
}