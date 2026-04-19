package com.reproductor.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "historial_gustos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class HistorialGustos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historial")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_cancion")
    private Cancion cancion;

    private String accion;

    private LocalDateTime fecha;
}
