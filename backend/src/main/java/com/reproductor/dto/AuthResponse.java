package com.reproductor.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor
public class AuthResponse {
    private Integer id;
    private String nombre;
    private String email;
    private String role;
    private String mensaje;
}
