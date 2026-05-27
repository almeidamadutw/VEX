package com.vex.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String login;

    @Column(name = "senha_hash")
    private String senhaHash;

    private String papel;

    private Boolean ativo;

    @Column(name = "criado_em")
    private LocalDateTime criadoEm;
}