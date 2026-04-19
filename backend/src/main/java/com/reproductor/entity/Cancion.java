package com.reproductor.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "canciones")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Cancion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cancion")
    private Integer id;

    private String titulo;
    private String artista;
    private String album;
    private String duracion;

    @Column(name = "url_audio")
    private String urlAudio;

    @Column(name = "portada_url")
    private String portadaUrl;

    @ManyToOne
    @JoinColumn(name = "id_genero")
    private Genero genero;
}
