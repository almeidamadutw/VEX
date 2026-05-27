package com.vex.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "veiculos")
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String placa;

    private String modelo;

    private String cor;

    @Column(name = "tipo_cliente")
    private String tipoCliente;

    @Column(name = "criado_em")
    private LocalDateTime criadoEm;
}