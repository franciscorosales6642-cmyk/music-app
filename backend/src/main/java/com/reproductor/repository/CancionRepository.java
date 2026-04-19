package com.reproductor.repository;

import com.reproductor.entity.Cancion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CancionRepository extends JpaRepository<Cancion, Integer> {
    List<Cancion> findByGeneroId(Integer generoId);
    List<Cancion> findByTituloContainingIgnoreCase(String titulo);
}
