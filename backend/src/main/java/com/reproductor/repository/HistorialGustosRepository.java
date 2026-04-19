package com.reproductor.repository;

import com.reproductor.entity.HistorialGustos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface HistorialGustosRepository extends JpaRepository<HistorialGustos, Integer> {
    @Query(value = """
        SELECT c.id_genero, COUNT(*) total
        FROM historial_gustos h
        INNER JOIN canciones c ON h.id_cancion = c.id_cancion
        WHERE h.id_usuario = :usuarioId
        GROUP BY c.id_genero
        ORDER BY total DESC
        """, nativeQuery = true)
    List<Object[]> obtenerGeneroFavorito(Integer usuarioId);
}
