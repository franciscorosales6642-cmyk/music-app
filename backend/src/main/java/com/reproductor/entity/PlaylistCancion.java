package com.reproductor.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "playlist_canciones")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PlaylistCancion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_playlist_cancion")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_playlist")
    private Playlist playlist;

    @ManyToOne
    @JoinColumn(name = "id_cancion")
    private Cancion cancion;
}
