package com.senai.escola.Controller;

import com.senai.escola.Dto.AlunoRequestDto;
import com.senai.escola.Dto.AlunoResponseDto;
import com.senai.escola.Service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    public ResponseEntity<AlunoResponseDto> matricularAluno(
            @RequestBody @Valid AlunoRequestDto dto) {

        AlunoResponseDto novoAluno = alunoService.matricularAluno(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoAluno);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponseDto> buscarAlunoPorId(
            @PathVariable Long id) {

        AlunoResponseDto aluno = alunoService.buscarPorId(id);

        return ResponseEntity.ok(aluno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoResponseDto> atualizarAluno(
            @PathVariable Long id,
            @RequestBody @Valid AlunoRequestDto dto) {

        AlunoResponseDto alunoAtualizado = alunoService.atualizarAluno(id, dto);

        return ResponseEntity.ok(alunoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAluno(@PathVariable Long id) {

        alunoService.deletarAluno(id);

        return ResponseEntity.noContent().build();
    }


}