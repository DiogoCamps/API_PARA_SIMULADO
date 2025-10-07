package com.senai.escola.Controller;

import com.senai.escola.Dto.ProfessorRequestDto;
import com.senai.escola.Dto.ProfessorResponseDto;
import com.senai.escola.Service.ProfessorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/professores") // Define o URI base para todos os endpoints do Professor
public class ProfessorController {

    // Injeta o Service (Lógica de Negócio)
    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    // 1. POST: Cria um novo Professor
    @PostMapping
    public ResponseEntity<ProfessorResponseDto> cadastrarProfessor(
            // @Valid garante que as regras de DTO (ex: @NotBlank) sejam verificadas
            @RequestBody @Valid ProfessorRequestDto dto) {

        ProfessorResponseDto novoProfessor = professorService.criarProfessor(dto);

        // Retorna 201 Created com o objeto recém-criado no corpo
        return ResponseEntity.status(HttpStatus.CREATED).body(novoProfessor);
    }

    // 2. GET: Busca um Professor por ID
    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponseDto> buscarProfessorPorId(
            // @PathVariable mapeia a variável {id} do URI
            @PathVariable Long id) {

        // O Service trata se o professor não for encontrado (retornando 404)
        ProfessorResponseDto professor = professorService.buscarPorId(id);

        // Retorna 200 OK
        return ResponseEntity.ok(professor);
    }

    // 3. PUT: Atualiza um Professor existente
    @PutMapping("/{id}")
    public ResponseEntity<ProfessorResponseDto> atualizarProfessor(
            @PathVariable Long id,
            @RequestBody @Valid ProfessorRequestDto dto) {

        // Este método 'atualizarProfessor' deve ser criado no seu ProfessorService
        ProfessorResponseDto professorAtualizado = professorService.atualizarProfessor(id, dto);

        // Retorna 200 OK com o objeto atualizado
        return ResponseEntity.ok(professorAtualizado);
    }

    // 4. DELETE: Deleta um Professor por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProfessor(@PathVariable Long id) {

        // Este método 'deletarProfessor' deve ser criado no seu ProfessorService
        professorService.deletarProfessor(id);

        // Retorna 204 No Content, indicando sucesso na deleção, mas sem corpo de resposta
        return ResponseEntity.noContent().build();
    }

    // Opcional: GET ALL (Buscar todos)
    /*
    @GetMapping
    public ResponseEntity<List<ProfessorResponseDto>> listarTodos() {
        List<ProfessorResponseDto> lista = professorService.listarTodos(); // Crie este método no Service
        return ResponseEntity.ok(lista);
    }
    */
}