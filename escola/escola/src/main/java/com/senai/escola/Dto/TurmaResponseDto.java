package com.senai.escola.Dto;

import com.senai.escola.Entity.Turno;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TurmaResponseDto {
    private Long id;
    private String codigoTurma;
    private String numeroSala;
    private Turno turno;
    private Long idProfessor;
}
