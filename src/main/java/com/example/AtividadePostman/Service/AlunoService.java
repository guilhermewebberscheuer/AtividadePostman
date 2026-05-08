package com.example.AtividadePostman.Service;

import com.example.AtividadePostman.Model.Aluno;
import com.example.AtividadePostman.Repository.AlunoRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class AlunoService {

    private final AlunoRepository repository;

    public List<Aluno> listar() {
        return repository.findAll();
    }

    public Aluno buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }

    public Aluno salvar(Aluno aluno) {
        return repository.save(aluno);
    }

    public Aluno atualizar(Long id, Aluno aluno) {

        Aluno alunoExistente = buscarPorId(id);

        alunoExistente.setNome(aluno.getNome());
        alunoExistente.setCurso(aluno.getCurso());
        alunoExistente.setMatricula(aluno.getMatricula());

        return repository.save(alunoExistente);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}