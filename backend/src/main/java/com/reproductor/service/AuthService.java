package com.reproductor.service;

import com.reproductor.dto.AuthResponse;
import com.reproductor.dto.LoginRequest;
import com.reproductor.dto.RegisterRequest;
import com.reproductor.entity.Role;
import com.reproductor.entity.Usuario;
import com.reproductor.repository.RoleRepository;
import com.reproductor.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthResponse register(RegisterRequest request) {
        if (usuarioRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("El correo ya está registrado.");
        }

        Role role = roleRepository.findByNombre("CLIENTE")
                .orElseThrow(() -> new RuntimeException("Rol CLIENTE no encontrado"));

        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setRole(role);

        Usuario saved = usuarioRepository.save(usuario);

        return new AuthResponse(saved.getId(), saved.getNombre(), saved.getEmail(),
                saved.getRole().getNombre(), "Usuario registrado correctamente");
    }

    public AuthResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return new AuthResponse(usuario.getId(), usuario.getNombre(), usuario.getEmail(),
                usuario.getRole().getNombre(), "Login correcto");
    }
}
