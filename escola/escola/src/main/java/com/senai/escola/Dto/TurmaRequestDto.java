package com.senai.escola.Dto;

import com.senai.escola.Entity.Turno;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TurmaRequestDto {
    @NotBlank
    private String codigoTurma;

    @NotBlank
    private String numeroSala;

    @NotNull
    private Turno turno;

    @NotNull
    private Long idProfessor;
}