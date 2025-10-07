package com.senai.escola.Service;

import com.senai.escola.Dto.ProfessorRequestDto;
import com.senai.escola.Dto.ProfessorResponseDto;
import com.senai.escola.Entity.Professor;
import com.senai.escola.Repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    private Professor toEntity(ProfessorRequestDto dto) {
        Professor professor = new Professor();
        professor.setNome(dto.getNome());
        professor.setCpf(dto.getCpf());
        professor.setAreaFormacao(dto.getAreaFormacao());
        return professor;
    }

    private ProfessorResponseDto toResponseDto(Professor professor) {
        ProfessorResponseDto dto = new ProfessorResponseDto();
        dto.setId(professor.getId());
        dto.setNome(professor.getNome());
        dto.setCpf(professor.getCpf());
        dto.setAreaFormacao(professor.getAreaFormacao());

        if (professor.getTurmas() != null) {
            List<String> codigosTurmas = professor.getTurmas().stream()
                    .map(turma -> turma.getCodigoTurma())
                    .collect(Collectors.toList());
            dto.setTurmasLecionadas(codigosTurmas);
        }

        return dto;
    }

    public ProfessorResponseDto criarProfessor(ProfessorRequestDto dto) {

        if (professorRepository.existsByCpf(dto.getCpf())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CPF já cadastrado no sistema.");
        }

        Professor professor = toEntity(dto);
        Professor professorSalvo = professorRepository.save(professor);

        return toResponseDto(professorSalvo);
    }

    public ProfessorResponseDto buscarPorId(Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Professor não encontrado com ID: " + id));

        return toResponseDto(professor);
    }

    public ProfessorResponseDto atualizarProfessor(Long id, ProfessorRequestDto dto) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Professor não encontrado para atualização com ID: " + id));

        if (!professor.getCpf().equals(dto.getCpf()) && professorRepository.existsByCpf(dto.getCpf())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Novo CPF já cadastrado por outro professor.");
        }

        professor.setNome(dto.getNome());
        professor.setCpf(dto.getCpf());
        professor.setAreaFormacao(dto.getAreaFormacao());
        Professor professorAtualizado = professorRepository.save(professor);
        return toResponseDto(professorAtualizado);
    }

    public void deletarProfessor(Long id) {
        if (!professorRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Professor não encontrado para exclusão com ID: " + id);
        }

        professorRepository.deleteById(id);
    }

    public List<ProfessorResponseDto> listarTodos() {
        return professorRepository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }
}