package com.reproductor.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class GustoRequest {
    private Integer usuarioId;
    private Integer cancionId;
    private String accion;
}
