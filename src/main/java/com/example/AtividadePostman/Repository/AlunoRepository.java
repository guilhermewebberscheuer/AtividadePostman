package com.example.AtividadePostman.Repository;

import com.example.AtividadePostman.Model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}