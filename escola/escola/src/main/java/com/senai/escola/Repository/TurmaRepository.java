package com.senai.escola.Repository;

import com.senai.escola.Entity.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TurmaRepository extends JpaRepository<Turma, Long> {
    boolean existsBycodigoTurma(String codigoTurma);

    boolean existsByCodigoTurma(String codigoTurma);
}
