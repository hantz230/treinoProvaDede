package com.senai.locadora.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

// Equivalente a: LimiteEstoqueDTO — jogos com quantidade disponível nos limites
@Getter
@AllArgsConstructor
public class LimiteEstoqueDTO {
    private String nomeJogo;
    private Integer quantidade;
    private String tipoLimite;      // "MINIMO" ou "MAXIMO"
    private Double percentualNivel; // 0% ou 100%
}
