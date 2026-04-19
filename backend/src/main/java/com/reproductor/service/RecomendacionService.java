package com.reproductor.service;

import com.reproductor.entity.Cancion;
import com.reproductor.repository.CancionRepository;
import com.reproductor.repository.HistorialGustosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecomendacionService {

    private final HistorialGustosRepository historialRepository;
    private final CancionRepository cancionRepository;

    public List<Cancion> recomendar(Integer usuarioId) {
        List<Object[]> resultados = historialRepository.obtenerGeneroFavorito(usuarioId);

        if (resultados.isEmpty()) {
            return cancionRepository.findAll().stream().limit(5).toList();
        }

        Number generoIdNumber = (Number) resultados.get(0)[0];
        Integer generoId = generoIdNumber.intValue();
        return cancionRepository.findByGeneroId(generoId).stream().limit(5).toList();
    }
}
