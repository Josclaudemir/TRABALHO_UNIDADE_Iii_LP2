package com.physicslab.service;

import com.physicslab.dto.RespostaDTO;
import com.physicslab.model.Questao;
import com.physicslab.model.Resposta;
import com.physicslab.repository.RespostaRepository;
import com.physicslab.util.IdGenerator;
import com.physicslab.util.PontuacaoUtil;
import org.springframework.stereotype.Service;

@Service
public class RespostaService {

    private final RespostaRepository repository;

    private final QuestaoService questaoService;

    private final AlunoService alunoService;

    public RespostaService(
            RespostaRepository repository,
            QuestaoService questaoService,
            AlunoService alunoService) {

        this.repository = repository;
        this.questaoService = questaoService;
        this.alunoService = alunoService;
    }

    public Resposta responder(
            RespostaDTO dto
    ) {

        Questao questao =
                questaoService.buscar(
                        dto.questaoId()
                );

        boolean acertou =
                dto.alternativaMarcada()
                        .equals(
                                questao.getAlternativaCorreta()
                        );

        Resposta resposta = new Resposta(
                IdGenerator.nextId(),
                dto.alunoId(),
                dto.questaoId(),
                dto.alternativaMarcada(),
                acertou
        );

        repository.salvar(resposta);

        if(acertou) {

            Integer pontos =
                    PontuacaoUtil.calcularPontos(
                            questao.getDificuldade()
                    );

            alunoService.adicionarPontuacao(
                    dto.alunoId(),
                    pontos
            );
        }

        return resposta;
    }
}