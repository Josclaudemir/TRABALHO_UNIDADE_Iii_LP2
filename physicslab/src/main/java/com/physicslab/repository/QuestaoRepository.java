package com.physicslab.repository;

import com.physicslab.model.Questao;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class QuestaoRepository {

    private final Map<Long, Questao> banco = new HashMap<>();

    public void salvar(Questao questao) {
        banco.put(questao.getId(), questao);
    }

    public Optional<Questao> buscar(Long id) {
        return Optional.ofNullable(banco.get(id));
    }

    public List<Questao> listar() {
        return new ArrayList<>(banco.values());
    }

    public void remover(Long id) {
        banco.remove(id);
    }
}