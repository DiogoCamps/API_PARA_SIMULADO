package com.senai.escola.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AlunoRequestDto {
    @NotBlank(message = "Matrícula é um campo obrigatório")
    private String matricula;
    @NotBlank(message = "Nome é um campo obrigatório")
    private String nome;
    @NotBlank(message = "CPF é um campo obrigatório")
    private String cpf;
    private LocalDate dataNascimento;
    private Long idTurma;
}
