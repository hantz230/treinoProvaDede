package com.senai.locadora.repository;

import com.senai.locadora.model.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface JogoRepository extends JpaRepository<Jogo, Long> {

    // Equivalente a: valor total por categoria (quantidade * valorAluguel)
    @Query("SELECT j.categoria, SUM(j.quantidade * j.valorAluguel) FROM Jogo j GROUP BY j.categoria")
    List<Object[]> findTotalPorCategoria();

    // Equivalente a: produtos nos limites mínimo (0) e máximo (100)
    @Query("SELECT j FROM Jogo j WHERE j.quantidade = 0 OR j.quantidade >= 100")
    List<Jogo> findJogosNosLimites();
}
