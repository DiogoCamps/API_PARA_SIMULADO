package com.senai.escola.Dto;

import com.senai.escola.Entity.Situacao;
import lombok.Data;
import java.time.LocalDate;

@Data
public class AlunoResponseDto {
    private Long id;
    private String matricula;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private Situacao situacao;
    private Long idTurma;
    private String codigoTurma;
}