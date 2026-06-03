package com.senai.locadora.service;

import com.senai.locadora.dto.CategoriaDTO;
import com.senai.locadora.dto.LimiteEstoqueDTO;
import com.senai.locadora.model.Jogo;
import com.senai.locadora.repository.JogoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JogoService {

    private final JogoRepository jogoRepository;

    // Equivalente a: listarTodos()
    public List<Jogo> listarTodos() {
        return jogoRepository.findAll();
    }

    // Equivalente a: cadastrar() — @Valid no Controller já aciona as validações do Model
    public Jogo cadastrar(Jogo jogo) {
        return jogoRepository.save(jogo);
    }

    // Equivalente a: listarTotalPorCategoria()
    public List<CategoriaDTO> listarTotalPorCategoria() {
        return jogoRepository.findTotalPorCategoria()
                .stream()
                .map(row -> new CategoriaDTO((String) row[0], (BigDecimal) row[1]))
                .collect(Collectors.toList());
    }

    // Equivalente a: listarProdutosNosLimites()
    public List<LimiteEstoqueDTO> listarJogosNosLimites() {
        return jogoRepository.findJogosNosLimites()
                .stream()
                .map(j -> {
                    String tipo = j.getQuantidade() == 0 ? "MINIMO" : "MAXIMO";
                    Double percentual = j.getQuantidade() == 0 ? 0.0 : 100.0;
                    return new LimiteEstoqueDTO(j.getNome(), j.getQuantidade(), tipo, percentual);
                })
                .collect(Collectors.toList());
    }
}
