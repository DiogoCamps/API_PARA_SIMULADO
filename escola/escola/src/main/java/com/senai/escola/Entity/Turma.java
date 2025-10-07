package com.senai.escola.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Turma implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigoTurma;
    private String numeroSala;
    @Enumerated(EnumType.STRING)
    private Turno turno;
    @OneToMany(mappedBy = "turma", cascade = CascadeType.PERSIST)
    private List<Aluno> alunos;
    @ManyToOne
    private Professor professor;
}
