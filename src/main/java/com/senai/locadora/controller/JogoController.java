package com.senai.locadora.controller;

import com.senai.locadora.dto.CategoriaDTO;
import com.senai.locadora.dto.LimiteEstoqueDTO;
import com.senai.locadora.model.Jogo;
import com.senai.locadora.service.JogoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/jogos")
@RequiredArgsConstructor
public class JogoController {

    private final JogoService jogoService;

    // Equivalente a: GET /produtos
    @GetMapping
    public ResponseEntity<List<Jogo>> listarTodos() {
        return ResponseEntity.ok(jogoService.listarTodos());
    }

    // Equivalente a: POST /produtos
    @PostMapping
    public ResponseEntity<Jogo> cadastrar(@Valid @RequestBody Jogo jogo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jogoService.cadastrar(jogo));
    }

    // Equivalente a: GET /produtos/categoria
    @GetMapping("/categoria")
    public ResponseEntity<List<CategoriaDTO>> listarPorCategoria() {
        return ResponseEntity.ok(jogoService.listarTotalPorCategoria());
    }

    // Equivalente a: GET /produtos/limites
    @GetMapping("/limites")
    public ResponseEntity<List<LimiteEstoqueDTO>> listarNosLimites() {
        return ResponseEntity.ok(jogoService.listarJogosNosLimites());
    }
}
