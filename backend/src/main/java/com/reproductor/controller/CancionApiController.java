package com.reproductor.controller;

import com.reproductor.dto.SongRequest;
import com.reproductor.entity.Cancion;
import com.reproductor.entity.Genero;
import com.reproductor.repository.CancionRepository;
import com.reproductor.repository.GeneroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/canciones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CancionApiController {

    private final CancionRepository cancionRepository;
    private final GeneroRepository generoRepository;

    @GetMapping
    public List<Cancion> listarTodas() {
        return cancionRepository.findAll();
    }

    @GetMapping("/genero/{idGenero}")
    public List<Cancion> porGenero(@PathVariable Integer idGenero) {
        return cancionRepository.findByGeneroId(idGenero);
    }

    @GetMapping("/buscar")
    public List<Cancion> buscar(@RequestParam String titulo) {
        return cancionRepository.findByTituloContainingIgnoreCase(titulo);
    }

    @PostMapping
    public Cancion guardarCancion(@RequestBody SongRequest request) {
        Genero genero = generoRepository.findById(request.getGeneroId())
                .orElseThrow(() -> new RuntimeException("Género no encontrado"));

        Cancion c = new Cancion();
        c.setTitulo(request.getTitulo());
        c.setArtista(request.getArtista());
        c.setAlbum(request.getAlbum());
        c.setDuracion(request.getDuracion());
        c.setUrlAudio(request.getUrlAudio());
        c.setPortadaUrl(request.getPortadaUrl());
        c.setGenero(genero);
        return cancionRepository.save(c);
    }
}
