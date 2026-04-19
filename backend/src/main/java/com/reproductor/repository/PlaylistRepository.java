package com.reproductor.repository;

import com.reproductor.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaylistRepository extends JpaRepository<Playlist, Integer> {
    List<Playlist> findByUsuarioId(Integer usuarioId);
}
