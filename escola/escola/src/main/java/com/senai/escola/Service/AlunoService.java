package com.senai.escola.Service;

import com.senai.escola.Dto.AlunoRequestDto;
import com.senai.escola.Dto.AlunoResponseDto;
import com.senai.escola.Entity.Aluno;
import com.senai.escola.Entity.Situacao;
import com.senai.escola.Entity.Turma;
import com.senai.escola.Repository.AlunoRepository;
import com.senai.escola.Repository.TurmaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final TurmaRepository turmaRepository;

    public AlunoService(AlunoRepository alunoRepository, TurmaRepository turmaRepository) {
        this.alunoRepository = alunoRepository;
        this.turmaRepository = turmaRepository;
    }

    // --- MÉTODOS DE CONVERSÃO DTO <-> ENTITY ---

    private Aluno toEntity(AlunoRequestDto dto, Turma turma) {
        Aluno aluno = new Aluno();
        aluno.setMatricula(dto.getMatricula());
        aluno.setNome(dto.getNome());
        aluno.setCpf(dto.getCpf());
        aluno.setDataNascimento(dto.getDataNascimento());
        aluno.setSituacao(Situacao.ATIVO);
        aluno.setTurma(turma);
        return aluno;
    }

    private AlunoResponseDto toResponseDto(Aluno aluno) {
        AlunoResponseDto dto = new AlunoResponseDto();
        dto.setId(aluno.getId());
        dto.setMatricula(aluno.getMatricula());
        dto.setNome(aluno.getNome());
        dto.setCpf(aluno.getCpf());
        dto.setDataNascimento(aluno.getDataNascimento());
        dto.setSituacao(aluno.getSituacao());

        if (aluno.getTurma() != null) {
            dto.setIdTurma(aluno.getTurma().getId());
            dto.setCodigoTurma(aluno.getTurma().getCodigoTurma());
        }
        return dto;
    }

    // --- 1. POST: Matricular Aluno ---
    public AlunoResponseDto matricularAluno(AlunoRequestDto dto) {

        if (alunoRepository.existsByMatricula(dto.getMatricula()) || alunoRepository.existsByCpf(dto.getCpf())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Matrícula ou CPF já cadastrado.");
        }

        Turma turma = turmaRepository.findById(dto.getIdTurma())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Turma não encontrada com ID: " + dto.getIdTurma()));

        Aluno aluno = toEntity(dto, turma);
        Aluno alunoSalvo = alunoRepository.save(aluno);

        return toResponseDto(alunoSalvo);
    }

    // --- 2. GET: Busca por ID ---
    public AlunoResponseDto buscarPorId(Long id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Aluno não encontrado com ID: " + id));

        return toResponseDto(aluno);
    }

    // --- 3. GET: Listar Todos ---
    public List<AlunoResponseDto> listarTodos() {
        return alunoRepository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // --- 4. PUT: Atualização ---
    public AlunoResponseDto atualizarAluno(Long id, AlunoRequestDto dto) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Aluno não encontrado para atualização com ID: " + id));

        if (!aluno.getCpf().equals(dto.getCpf()) && alunoRepository.existsByCpf(dto.getCpf())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Novo CPF já cadastrado por outro aluno.");
        }

        Turma novaTurma = turmaRepository.findById(dto.getIdTurma())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Turma não encontrada com ID: " + dto.getIdTurma()));

        aluno.setMatricula(dto.getMatricula());
        aluno.setNome(dto.getNome());
        aluno.setCpf(dto.getCpf());
        aluno.setDataNascimento(dto.getDataNascimento());
        aluno.setTurma(novaTurma);

        Aluno alunoAtualizado = alunoRepository.save(aluno);
        return toResponseDto(alunoAtualizado);
    }

    // --- 5. DELETE: Deleção ---
    public void deletarAluno(Long id) {
        if (!alunoRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Aluno não encontrado para exclusão com ID: " + id);
        }

        alunoRepository.deleteById(id);
    }
}