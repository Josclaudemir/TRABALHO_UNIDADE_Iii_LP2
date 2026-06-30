package com.physicslab.repository;

import com.physicslab.model.Resposta;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class RespostaRepository {

    private final Map<Long, Resposta> banco = new HashMap<>();

    public void salvar(Resposta resposta) {
        banco.put(resposta.getId(), resposta);
    }

    public List<Resposta> listar() {
        return new ArrayList<>(banco.values());
    }
}