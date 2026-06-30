package com.physicslab.model;

import com.physicslab.model.enums.AssuntoFisica;
import com.physicslab.model.enums.Dificuldade;

import java.util.List;

public class Questao {

    private Long id;

    private String enunciado;

    private List<String> alternativas;

    private Integer alternativaCorreta;

    private Dificuldade dificuldade;

    private AssuntoFisica assunto;

    public Questao() {
    }

    public Questao(Long id,
                   String enunciado,
                   List<String> alternativas,
                   Integer alternativaCorreta,
                   Dificuldade dificuldade,
                   AssuntoFisica assunto) {

        this.id = id;
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.alternativaCorreta = alternativaCorreta;
        this.dificuldade = dificuldade;
        this.assunto = assunto;
    }

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getAlternativaCorreta() {
		// TODO Auto-generated method stub
		return null;
	}

	public Dificuldade getDificuldade() {
		// TODO Auto-generated method stub
		return null;
	}

    // getters e setters
}