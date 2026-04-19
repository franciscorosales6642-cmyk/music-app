package com.reproductor.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "generos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Genero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_genero")
    private Integer id;

    private String nombre;
}
