package com.vex.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "registros_permanencia")
public class RegistroPermanencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "veiculo_id")
    private Long veiculoId;

    @Column(name = "usuario_entrada_id")
    private Long usuarioEntradaId;

    @Column(name = "usuario_saida_id")
    private Long usuarioSaidaId;

    @Column(name = "data_entrada")
    private LocalDateTime dataEntrada;

    @Column(name = "data_saida")
    private LocalDateTime dataSaida;

    @Column(name = "tempo_minutos")
    private Integer tempoMinutos;

    @Column(name = "valor_calculado")
    private BigDecimal valorCalculado;

    @Column(name = "valor_pago")
    private BigDecimal valorPago;

    private String status;

    @Column(name = "criado_em")
    private LocalDateTime criadoEm;
}