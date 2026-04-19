package com.reproductor.controller;

import com.reproductor.dto.GustoRequest;
import com.reproductor.dto.PlaylistRequest;
import com.reproductor.entity.*;
import com.reproductor.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/cliente")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PlaylistApiController {

    private final PlaylistRepository playlistRepository;
    private final UsuarioRepository usuarioRepository;
    private final CancionRepository cancionRepository;
    private final PlaylistCancionRepository playlistCancionRepository;
    private final HistorialGustosRepository historialGustosRepository;

    @PostMapping("/playlists")
    public Playlist crearPlaylist(@RequestBody PlaylistRequest request) {
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Playlist playlist = new Playlist();
        playlist.setNombre(request.getNombre());
        playlist.setUsuario(usuario);
        return playlistRepository.save(playlist);
    }

    @GetMapping("/playlists/usuario/{usuarioId}")
    public List<Playlist> obtenerPorUsuario(@PathVariable Integer usuarioId) {
        return playlistRepository.findByUsuarioId(usuarioId);
    }

    @PostMapping("/playlists/{playlistId}/canciones/{cancionId}")
    public String agregarCancion(@PathVariable Integer playlistId, @PathVariable Integer cancionId) {
        if (playlistCancionRepository.findByPlaylistIdAndCancionId(playlistId, cancionId).isPresent()) {
            return "La canción ya está agregada a la playlist";
        }

        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new RuntimeException("Playlist no encontrada"));
        Cancion cancion = cancionRepository.findById(cancionId)
                .orElseThrow(() -> new RuntimeException("Canción no encontrada"));

        PlaylistCancion relation = new PlaylistCancion();
        relation.setPlaylist(playlist);
        relation.setCancion(cancion);
        playlistCancionRepository.save(relation);

        HistorialGustos historial = new HistorialGustos();
        historial.setUsuario(playlist.getUsuario());
        historial.setCancion(cancion);
        historial.setAccion("AGREGADA_PLAYLIST");
        historial.setFecha(LocalDateTime.now());
        historialGustosRepository.save(historial);

        return "Canción agregada correctamente";
    }

    @PostMapping("/gustos")
    public String registrarGusto(@RequestBody GustoRequest request) {
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Cancion cancion = cancionRepository.findById(request.getCancionId())
                .orElseThrow(() -> new RuntimeException("Canción no encontrada"));

        HistorialGustos historial = new HistorialGustos();
        historial.setUsuario(usuario);
        historial.setCancion(cancion);
        historial.setAccion(request.getAccion());
        historial.setFecha(LocalDateTime.now());

        historialGustosRepository.save(historial);

        return "Gusto registrado correctamente";
    }
}
