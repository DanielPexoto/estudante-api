package com.imepac.estudante_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "estudantes")
@Data
public class Estudante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private String curso;
    private Double media;
}