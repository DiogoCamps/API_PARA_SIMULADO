package com.senai.escola.Controller;

import com.senai.escola.Dto.TurmaRequestDto;
import com.senai.escola.Dto.TurmaResponseDto;
import com.senai.escola.Service.TurmaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaService turmaService;

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    @PostMapping
    public ResponseEntity<TurmaResponseDto> criarTurma(
            @RequestBody @Valid TurmaRequestDto dto) {

        TurmaResponseDto novaTurma = turmaService.criarTurma(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(novaTurma);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurmaResponseDto> buscarTurmaPorId(
            @PathVariable Long id) {

        TurmaResponseDto turma = turmaService.buscarPorId(id);

        return ResponseEntity.ok(turma);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurmaResponseDto> atualizarTurma(
            @PathVariable Long id,
            @RequestBody @Valid TurmaRequestDto dto) {

        TurmaResponseDto turmaAtualizado = turmaService.atualizarTurma(id, dto);

        return ResponseEntity.ok(turmaAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTurma(@PathVariable Long id) {

        turmaService.deletarTurma(id);

        return ResponseEntity.noContent().build();
    }


}