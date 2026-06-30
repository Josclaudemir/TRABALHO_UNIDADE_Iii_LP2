package com.physicslab.service;

import com.physicslab.model.Aluno;
import com.physicslab.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class RankingService {

    private final AlunoRepository repository;

    public RankingService(AlunoRepository repository) {
        this.repository = repository;
    }

    public List<Aluno> gerarRanking() {

        return repository
                .listarTodos()
                .stream()
                .sorted(
                        Comparator.comparing(
                                Aluno::getPontuacao
                        ).reversed()
                )
                .toList();
    }
}