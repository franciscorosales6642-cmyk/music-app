package com.reproductor.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SongRequest {
    private String titulo;
    private String artista;
    private String album;
    private String duracion;
    private String urlAudio;
    private String portadaUrl;
    private Integer generoId;
}
