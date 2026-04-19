package com.reproductor.repository;

import com.reproductor.entity.PlaylistCancion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PlaylistCancionRepository extends JpaRepository<PlaylistCancion, Integer> {
    List<PlaylistCancion> findByPlaylistId(Integer playlistId);
    Optional<PlaylistCancion> findByPlaylistIdAndCancionId(Integer playlistId, Integer cancionId);
}
