package com.senai.locadora.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.math.BigDecimal;

// Equivalente a: valor total por categoria do produto
@Getter
@AllArgsConstructor
public class CategoriaDTO {
    private String categoria;
    private BigDecimal valorTotal;


}
