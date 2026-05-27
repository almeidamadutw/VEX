package com.vex.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class SaidaVeiculoRequest {

    @NotBlank
    private String placa;

    @NotNull
    private BigDecimal valorPago;

    @NotBlank
    private String formaPagamento;
}