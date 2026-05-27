package com.vex.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntradaVeiculoRequest {

    @NotBlank
    private String placa;

    @NotBlank
    private String modelo;

    @NotBlank
    private String cor;

    private String tipoCliente;
}