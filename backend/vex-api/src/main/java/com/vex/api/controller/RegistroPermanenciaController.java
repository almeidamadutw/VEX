package com.vex.api.controller;

import com.vex.api.dto.EntradaVeiculoRequest;
import com.vex.api.dto.SaidaVeiculoRequest;
import com.vex.api.model.Pagamento;
import com.vex.api.model.RegistroPermanencia;
import com.vex.api.model.Veiculo;
import com.vex.api.repository.PagamentoRepository;
import com.vex.api.repository.RegistroPermanenciaRepository;
import com.vex.api.repository.VeiculoRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/registros")
public class RegistroPermanenciaController {

    private final RegistroPermanenciaRepository registroRepository;
    private final VeiculoRepository veiculoRepository;
    private final PagamentoRepository pagamentoRepository;

    public RegistroPermanenciaController(
            RegistroPermanenciaRepository registroRepository,
            VeiculoRepository veiculoRepository,
            PagamentoRepository pagamentoRepository
    ) {
        this.registroRepository = registroRepository;
        this.veiculoRepository = veiculoRepository;
        this.pagamentoRepository = pagamentoRepository;
    }

    @GetMapping
    public List<RegistroPermanencia> listar() {
        return registroRepository.findAll();
    }

    @GetMapping("/abertos")
    public List<RegistroPermanencia> listarAbertos() {
        return registroRepository.findByStatus("ABERTO");
    }

    @PostMapping("/entrada")
    public RegistroPermanencia registrarEntrada(@Valid @RequestBody EntradaVeiculoRequest request) {
        String placaNormalizada = request.getPlaca().trim().toUpperCase();

        Veiculo veiculo = veiculoRepository.findByPlaca(placaNormalizada)
                .orElseGet(() -> {
                    Veiculo novoVeiculo = new Veiculo();
                    novoVeiculo.setPlaca(placaNormalizada);
                    novoVeiculo.setModelo(request.getModelo().trim());
                    novoVeiculo.setCor(request.getCor().trim());
                    novoVeiculo.setTipoCliente(
                            request.getTipoCliente() == null || request.getTipoCliente().isBlank()
                                    ? "ROTATIVO"
                                    : request.getTipoCliente().trim().toUpperCase()
                    );
                    novoVeiculo.setCriadoEm(LocalDateTime.now());
                    return veiculoRepository.save(novoVeiculo);
                });

        registroRepository.findByVeiculoIdAndStatus(veiculo.getId(), "ABERTO")
                .ifPresent(registro -> {
                    throw new RuntimeException("Este veículo já possui uma entrada em aberto.");
                });

        RegistroPermanencia registro = new RegistroPermanencia();
        registro.setVeiculoId(veiculo.getId());
        registro.setUsuarioEntradaId(2L);
        registro.setDataEntrada(LocalDateTime.now());
        registro.setStatus("ABERTO");
        registro.setCriadoEm(LocalDateTime.now());

        return registroRepository.save(registro);
    }

    @PostMapping("/saida")
    public RegistroPermanencia registrarSaida(@Valid @RequestBody SaidaVeiculoRequest request) {
        String placaNormalizada = request.getPlaca().trim().toUpperCase();

        Veiculo veiculo = veiculoRepository.findByPlaca(placaNormalizada)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado."));

        RegistroPermanencia registro = registroRepository
                .findByVeiculoIdAndStatus(veiculo.getId(), "ABERTO")
                .orElseThrow(() -> new RuntimeException("Este veículo não possui entrada em aberto."));

        LocalDateTime agora = LocalDateTime.now();
        long minutos = Duration.between(registro.getDataEntrada(), agora).toMinutes();

        registro.setDataSaida(agora);
        registro.setTempoMinutos((int) minutos);
        registro.setValorCalculado(calcularValor(minutos));
        registro.setValorPago(request.getValorPago());
        registro.setUsuarioSaidaId(2L);
        registro.setStatus("FINALIZADO");

        RegistroPermanencia registroSalvo = registroRepository.save(registro);

        Pagamento pagamento = new Pagamento();
        pagamento.setRegistroId(registroSalvo.getId());
        pagamento.setFormaPagamento(request.getFormaPagamento().trim().toUpperCase());
        pagamento.setValor(request.getValorPago());
        pagamento.setPagoEm(agora);

        pagamentoRepository.save(pagamento);

        return registroSalvo;
    }

    private BigDecimal calcularValor(long minutos) {
        if (minutos <= 10) {
            return BigDecimal.ZERO;
        }

        long horas = (long) Math.ceil(minutos / 60.0);
        return BigDecimal.valueOf(horas * 10.00);
    }
}