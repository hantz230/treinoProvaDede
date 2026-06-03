package com.senai.locadora.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.math.BigDecimal;

// Equivalente a: MaiorSaidaDTO — jogo mais alugado no período (3 campos)
@Getter
@AllArgsConstructor
public class MaisAlugadoDTO {

    private String nomeJogo;                // 1
    private Long quantidadeTotalAluguel;    // 2 (equivale a: quantidade total de saída)
    private BigDecimal valorTotalAlugueis;  // 3 (equivale a: valor total financeiro saídas)


}
