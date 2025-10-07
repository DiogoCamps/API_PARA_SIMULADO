package com.senai.escola.Dto;

import lombok.Data;

import java.util.List;
@Data
public class ProfessorResponseDto {
    private Long id;
    private String nome;
    private String cpf;
    private String areaFormacao;
    private List<String> turmasLecionadas;
}
