package com.senai.locadora.service;

import com.senai.locadora.model.CadastroJogo;
import com.senai.locadora.model.Jogo;
import com.senai.locadora.repository.CadastroJogoRepository;
import com.senai.locadora.repository.JogoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CadastroJogoService {

    private final CadastroJogoRepository cadastroJogoRepository;
    private final JogoRepository jogoRepository;

    // Equivalente a: registrarEntrada() — adiciona quantidade disponível
    @Transactional
    public CadastroJogo registrar(CadastroJogo cadastro) {

        Jogo jogo = jogoRepository.findById(cadastro.getJogo().getId())
                .orElseThrow(() -> new RuntimeException("Jogo não encontrado"));

        // Atualiza a quantidade disponível
        jogo.setQuantidade(jogo.getQuantidade() + cadastro.getQuantidade());
        jogoRepository.save(jogo);

        cadastro.setJogo(jogo);
        return cadastroJogoRepository.save(cadastro);
    }

    public List<CadastroJogo> listarTodos() {
        return cadastroJogoRepository.findAll();
    }
}
