package com.senai.locadora.controller;

import com.senai.locadora.dto.HistoricoDTO;
import com.senai.locadora.dto.MaisAlugadoDTO;
import com.senai.locadora.model.Aluguel;
import com.senai.locadora.service.AluguelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/alugueis")
@RequiredArgsConstructor
public class AluguelController {

    private final AluguelService aluguelService;

    // Equivalente a: GET /saidas
    @GetMapping
    public ResponseEntity<List<Aluguel>> listarTodos() {
        return ResponseEntity.ok(aluguelService.listarTodosOrdenadosPorData());
    }

    // Equivalente a: POST /saidas
    @PostMapping
    public ResponseEntity<Aluguel> registrar(@Valid @RequestBody Aluguel aluguel) {
        return ResponseEntity.status(HttpStatus.CREATED).body(aluguelService.registrar(aluguel));
    }

    // Equivalente a: GET /saidas/movimentacoes
    @GetMapping("/historico")
    public ResponseEntity<List<HistoricoDTO>> listarHistorico(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFinal) {
        return ResponseEntity.ok(aluguelService.listarHistoricoPorPeriodo(dataInicial, dataFinal));
    }

    // Equivalente a: GET /saidas/maior-saida
    @GetMapping("/mais-alugados")
    public ResponseEntity<List<MaisAlugadoDTO>> listarMaisAlugados(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFinal) {
        return ResponseEntity.ok(aluguelService.listarMaisAlugadosPorPeriodo(dataInicial, dataFinal));
    }
}
