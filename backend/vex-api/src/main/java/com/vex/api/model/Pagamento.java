package com.vex.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "pagamentos")
public class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "registro_id")
    private Long registroId;

    @Column(name = "forma_pagamento")
    private String formaPagamento;

    private BigDecimal valor;

    @Column(name = "pago_em")
    private LocalDateTime pagoEm;
}