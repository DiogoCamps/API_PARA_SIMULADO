package com.senai.escola.Service;

import com.senai.escola.Dto.TurmaRequestDto;
import com.senai.escola.Dto.TurmaResponseDto;
import com.senai.escola.Entity.Professor;
import com.senai.escola.Entity.Turma;
import com.senai.escola.Repository.ProfessorRepository;
import com.senai.escola.Repository.TurmaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;
    private final ProfessorRepository professorRepository;

    public TurmaService(TurmaRepository turmaRepository, ProfessorRepository professorRepository) {
        this.turmaRepository = turmaRepository;
        this.professorRepository = professorRepository;
    }

    // --- MÉTODOS DE CONVERSÃO DTO <-> ENTITY ---

    private Turma toEntity(TurmaRequestDto dto, Professor professor) {
        Turma turma = new Turma();
        turma.setCodigoTurma(dto.getCodigoTurma());
        turma.setNumeroSala(dto.getNumeroSala());
        turma.setTurno(dto.getTurno());
        turma.setProfessor(professor);
        return turma;
    }

    private TurmaResponseDto toResponseDto(Turma turma) {
        TurmaResponseDto dto = new TurmaResponseDto();
        dto.setId(turma.getId());
        dto.setCodigoTurma(turma.getCodigoTurma());
        dto.setNumeroSala(turma.getNumeroSala());
        dto.setTurno(turma.getTurno());

        if (turma.getProfessor() != null) {
            dto.setIdProfessor(turma.getProfessor().getId());
        }
        return dto;
    }

    // --- 1. POST: Criação ---
    public TurmaResponseDto criarTurma(TurmaRequestDto dto) {

        if (turmaRepository.existsByCodigoTurma(dto.getCodigoTurma())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Código de turma já cadastrado no sistema.");
        }

        Professor professor = professorRepository.findById(dto.getIdProfessor())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Professor não encontrado com ID: " + dto.getIdProfessor()));

        Turma turma = toEntity(dto, professor);
        Turma turmaSalva = turmaRepository.save(turma);

        return toResponseDto(turmaSalva);
    }

    // --- 2. GET: Busca por ID ---
    public TurmaResponseDto buscarPorId(Long id) {
        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Turma não encontrada com ID: " + id));

        return toResponseDto(turma);
    }

    // --- 3. GET: Listar Todos ---
    public List<TurmaResponseDto> listarTodos() {
        return turmaRepository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // --- 4. PUT: Atualização ---
    public TurmaResponseDto atualizarTurma(Long id, TurmaRequestDto dto) {
        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Turma não encontrada para atualização com ID: " + id));

        if (!turma.getCodigoTurma().equals(dto.getCodigoTurma()) && turmaRepository.existsByCodigoTurma(dto.getCodigoTurma())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Novo Código de Turma já cadastrado.");
        }

        Professor novoProfessor = professorRepository.findById(dto.getIdProfessor())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Novo Professor não encontrado com ID: " + dto.getIdProfessor()));

        turma.setCodigoTurma(dto.getCodigoTurma());
        turma.setNumeroSala(dto.getNumeroSala());
        turma.setTurno(dto.getTurno());
        turma.setProfessor(novoProfessor);

        Turma turmaAtualizada = turmaRepository.save(turma);
        return toResponseDto(turmaAtualizada);
    }

    // --- 5. DELETE: Deleção ---
    public void deletarTurma(Long id) {
        if (!turmaRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Turma não encontrada para exclusão com ID: " + id);
        }

        turmaRepository.deleteById(id);
    }
}