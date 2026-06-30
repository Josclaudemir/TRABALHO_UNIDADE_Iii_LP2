package com.physicslab.repository;

import com.physicslab.model.Aluno;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class AlunoRepository {

    private final Map<Long, Aluno> banco = new HashMap<>();

    public void salvar(Aluno aluno) {
        banco.put(aluno.getId(), aluno);
    }

    public Optional<Aluno> buscarPorId(Long id) {
        return Optional.ofNullable(banco.get(id));
    }

    public List<Aluno> listarTodos() {
        return new ArrayList<>(banco.values());
    }

    public void remover(Long id) {
        banco.remove(id);
    }
}