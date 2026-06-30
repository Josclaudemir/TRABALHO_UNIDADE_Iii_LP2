package com.physicslab.service;

import com.physicslab.dto.QuestaoDTO;
import com.physicslab.model.Questao;
import com.physicslab.repository.QuestaoRepository;
import com.physicslab.util.IdGenerator;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestaoService {

    private final QuestaoRepository repository;

    public QuestaoService(QuestaoRepository repository) {
        this.repository = repository;
    }

    public Questao cadastrar(QuestaoDTO dto) {

        Questao questao = new Questao(
                IdGenerator.nextId(),
                dto.enunciado(),
                dto.alternativas(),
                dto.alternativaCorreta(),
                dto.dificuldade(),
                dto.assunto()
        );

        repository.salvar(questao);

        return questao;
    }

    public List<Questao> listar() {
        return repository.listar();
    }

    public Questao buscar(Long id) {

        return repository
                .buscar(id)
                .orElseThrow(() ->
                        new RuntimeException("Questão não encontrada"));
    }

    public void remover(Long id) {
        repository.remover(id);
    }
}