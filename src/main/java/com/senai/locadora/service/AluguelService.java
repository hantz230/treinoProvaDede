package com.senai.locadora.service;

import com.senai.locadora.dto.HistoricoDTO;
import com.senai.locadora.dto.MaisAlugadoDTO;
import com.senai.locadora.model.Aluguel;
import com.senai.locadora.model.CadastroJogo;
import com.senai.locadora.model.Jogo;
import com.senai.locadora.repository.AluguelRepository;
import com.senai.locadora.repository.CadastroJogoRepository;
import com.senai.locadora.repository.JogoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AluguelService {

    private final AluguelRepository aluguelRepository;
    private final CadastroJogoRepository cadastroJogoRepository;
    private final JogoRepository jogoRepository;

    // Equivalente a: listarTodasOrdenadaPorData()
    public List<Aluguel> listarTodosOrdenadosPorData() {
        return aluguelRepository.findAllByOrderByDataAluguelDesc();
    }

    // Equivalente a: registrarSaida()
    @Transactional
    public Aluguel registrar(Aluguel aluguel) {

        Jogo jogo = jogoRepository.findById(aluguel.getJogo().getId())
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));

        if (aluguel.getQuantidade() > jogo.getQuantidade()) {
            throw new RuntimeException("Quantidade indisponível. Disponível: " + jogo.getQuantidade());
        }

        jogo.setQuantidade(jogo.getQuantidade() - aluguel.getQuantidade());
        jogoRepository.save(jogo);

        aluguel.setJogo(jogo);
        return aluguelRepository.save(aluguel);
    }

    // Equivalente a: listarMovimentacoesPorPeriodo() — monta HistoricoDTO em Java
    public List<HistoricoDTO> listarHistoricoPorPeriodo(LocalDate inicio, LocalDate fim) {

        List<Jogo> jogos             = jogoRepository.findAll();
        List<CadastroJogo> cadastros = cadastroJogoRepository.findByDataCadastroBetween(inicio, fim);
        List<Aluguel> alugueis       = aluguelRepository.findByDataAluguelBetween(inicio, fim);

        return jogos.stream().map(j -> {

            long totalCadastros = cadastros.stream()
                    .filter(c -> c.getJogo().getId().equals(j.getId()))
                    .mapToLong(CadastroJogo::getQuantidade)
                    .sum();

            long totalAlugueis = alugueis.stream()
                    .filter(a -> a.getJogo().getId().equals(j.getId()))
                    .mapToLong(Aluguel::getQuantidade)
                    .sum();

            BigDecimal valorCadastros = j.getValorAluguel()
                    .multiply(BigDecimal.valueOf(totalCadastros));

            BigDecimal valorAlugueis = j.getValorAluguel()
                    .multiply(BigDecimal.valueOf(totalAlugueis));

            return new HistoricoDTO(
                    j.getNome(),
                    j.getPlataforma(),
                    totalCadastros,
                    totalAlugueis,
                    totalCadastros - totalAlugueis,
                    valorCadastros,
                    valorAlugueis
            );

        }).collect(Collectors.toList());
    }

    // Equivalente a: listarMaiorSaidaPorPeriodo() — agrupa e ordena em Java
    public List<MaisAlugadoDTO> listarMaisAlugadosPorPeriodo(LocalDate inicio, LocalDate fim) {

        List<Aluguel> alugueis = aluguelRepository.findByDataAluguelBetween(inicio, fim);

        return alugueis.stream()
                .collect(Collectors.groupingBy(Aluguel::getJogo))
                .entrySet().stream()
                .map(entry -> {
                    Jogo j     = entry.getKey();
                    long total = entry.getValue().stream()
                            .mapToLong(Aluguel::getQuantidade)
                            .sum();
                    BigDecimal valor = j.getValorAluguel()
                            .multiply(BigDecimal.valueOf(total));
                    return new MaisAlugadoDTO(j.getNome(), total, valor);
                })
                .sorted(Comparator.comparingLong(
                        MaisAlugadoDTO::getQuantidadeTotalAluguel).reversed())
                .collect(Collectors.toList());
    }
}