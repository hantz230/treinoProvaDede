package com.senai.locadora.repository;

import com.senai.locadora.model.CadastroJogo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CadastroJogoRepository extends JpaRepository<CadastroJogo, Long> {

    List<CadastroJogo> findByDataCadastroBetween(LocalDate inicio, LocalDate fim);
}
