package com.reproductor.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PlaylistRequest {
    private String nombre;
    private Integer usuarioId;
}
