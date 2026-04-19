package com.reproductor.controller;

import com.reproductor.dto.LoginRequest;
import com.reproductor.entity.Cancion;
import com.reproductor.entity.Genero;
import com.reproductor.entity.Usuario;
import com.reproductor.repository.CancionRepository;
import com.reproductor.repository.GeneroRepository;
import com.reproductor.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class AdminWebController {

    private final UsuarioRepository usuarioRepository;
    private final CancionRepository cancionRepository;
    private final GeneroRepository generoRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute LoginRequest request, HttpSession session, Model model) {
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail()).orElse(null);
        if (usuario == null || !"ADMIN".equalsIgnoreCase(usuario.getRole().getNombre()) ||
                !passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            model.addAttribute("error", "Credenciales inválidas");
            return "login";
        }
        session.setAttribute("adminId", usuario.getId());
        session.setAttribute("adminNombre", usuario.getNombre());
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (session.getAttribute("adminId") == null) return "redirect:/login";
        model.addAttribute("totalCanciones", cancionRepository.count());
        model.addAttribute("totalGeneros", generoRepository.count());
        model.addAttribute("adminNombre", session.getAttribute("adminNombre"));
        return "dashboard";
    }

    @GetMapping("/admin/canciones")
    public String canciones(HttpSession session, Model model) {
        if (session.getAttribute("adminId") == null) return "redirect:/login";
        model.addAttribute("canciones", cancionRepository.findAll());
        return "canciones";
    }

    @GetMapping("/admin/canciones/nueva")
    public String nuevaCancion(HttpSession session, Model model) {
        if (session.getAttribute("adminId") == null) return "redirect:/login";
        model.addAttribute("cancion", new Cancion());
        model.addAttribute("generos", generoRepository.findAll());
        return "song-form";
    }

    @PostMapping("/admin/canciones/guardar")
    public String guardarCancion(@ModelAttribute Cancion cancion, @RequestParam Integer generoId, HttpSession session) {
        if (session.getAttribute("adminId") == null) return "redirect:/login";
        Genero genero = generoRepository.findById(generoId).orElseThrow();
        cancion.setGenero(genero);
        cancionRepository.save(cancion);
        return "redirect:/admin/canciones";
    }

    @GetMapping("/admin/canciones/editar/{id}")
    public String editarCancion(@PathVariable Integer id, HttpSession session, Model model) {
        if (session.getAttribute("adminId") == null) return "redirect:/login";
        model.addAttribute("cancion", cancionRepository.findById(id).orElseThrow());
        model.addAttribute("generos", generoRepository.findAll());
        return "song-form";
    }

    @GetMapping("/admin/canciones/eliminar/{id}")
    public String eliminarCancion(@PathVariable Integer id, HttpSession session) {
        if (session.getAttribute("adminId") == null) return "redirect:/login";
        cancionRepository.deleteById(id);
        return "redirect:/admin/canciones";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
