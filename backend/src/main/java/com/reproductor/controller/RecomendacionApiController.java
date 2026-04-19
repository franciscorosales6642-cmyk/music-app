package com.reproductor.controller;

import com.reproductor.entity.Cancion;
import com.reproductor.service.RecomendacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cliente/recomendaciones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RecomendacionApiController {

    private final RecomendacionService recomendacionService;

    @GetMapping("/{usuarioId}")
    public List<Cancion> recomendar(@PathVariable Integer usuarioId) {
        return recomendacionService.recomendar(usuarioId);
    }
}
