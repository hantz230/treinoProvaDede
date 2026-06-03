package com.senai.locadora.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter @Setter
@Entity
@Table(name = "jogo")
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Column(nullable = false)
    private String nome;

    // Equivalente a: Categoria do produto
    @NotBlank(message = "Categoria é obrigatória")
    @Column(nullable = false)
    private String categoria;

    @NotBlank(message = "Plataforma é obrigatória")
    @Column(nullable = false)
    private String plataforma;

    // Equivalente a: Quantidade em estoque
    @NotNull(message = "Quantidade é obrigatória")
    @Min(value = 0, message = "Quantidade não pode ser negativa")
    @Column(nullable = false)
    private Integer quantidade;

    // Equivalente a: Valor unitário
    @NotNull(message = "Valor de aluguel é obrigatório")
    @DecimalMin(value = "0.01", message = "Valor de aluguel deve ser maior que zero")
    @Column(name = "valor_aluguel", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorAluguel;
}
