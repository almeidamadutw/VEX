package com.vex.api.repository;

import com.vex.api.model.RegistroPermanencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistroPermanenciaRepository extends JpaRepository<RegistroPermanencia, Long> {

    List<RegistroPermanencia> findByStatus(String status);

    Optional<RegistroPermanencia> findByVeiculoIdAndStatus(Long veiculoId, String status);
}