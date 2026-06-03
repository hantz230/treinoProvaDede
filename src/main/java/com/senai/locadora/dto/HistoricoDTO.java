package com.senai.locadora.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import java.math.BigDecimal;

// Equivalente a: MovimentacaoDTO — histórico de aluguéis por período (7 campos)
@Data
@AllArgsConstructor
public class HistoricoDTO {

    private String nomeJogo;              // 1
    private String plataforma;            // 2 (equivale a: unidade de medida)
    private Long totalCadastros;          // 3 (equivale a: total de entradas)
    private Long totalAlugueis;           // 4 (equivale a: total de saídas)
    private Long saldoPeriodo;            // 5
    private BigDecimal valorTotalCadastros; // 6 (equivale a: valor total financeiro entradas)
    private BigDecimal valorTotalAlugueis;  // 7 (equivale a: valor total financeiro saídas)

}
