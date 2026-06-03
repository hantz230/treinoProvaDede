package com.senai.locadora.repository;


import com.senai.locadora.model.Aluguel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AluguelRepository extends JpaRepository<Aluguel, Long> {

    List<Aluguel> findAllByOrderByDataAluguelDesc();

    List<Aluguel> findByDataAluguelBetween(LocalDate inicio, LocalDate fim);
}
