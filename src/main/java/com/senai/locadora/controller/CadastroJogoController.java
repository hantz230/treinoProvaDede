package com.senai.locadora.controller;

import com.senai.locadora.model.CadastroJogo;
import com.senai.locadora.service.CadastroJogoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cadastros")
@RequiredArgsConstructor
public class CadastroJogoController {

    private final CadastroJogoService cadastroJogoService;

    // Equivalente a: POST /entradas
    @PostMapping
    public ResponseEntity<CadastroJogo> registrar(@Valid @RequestBody CadastroJogo cadastro) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cadastroJogoService.registrar(cadastro));
    }

    @GetMapping
    public ResponseEntity<List<CadastroJogo>> listarTodos() {
        return ResponseEntity.ok(cadastroJogoService.listarTodos());
    }
}
