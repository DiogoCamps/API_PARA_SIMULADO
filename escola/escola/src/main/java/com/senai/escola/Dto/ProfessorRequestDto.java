package com.senai.escola.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProfessorRequestDto {
    @NotBlank
    private String nome;

    @NotBlank
    private String cpf;

    @NotBlank
    private String areaFormacao;
    // Não tem 'id' aqui
}