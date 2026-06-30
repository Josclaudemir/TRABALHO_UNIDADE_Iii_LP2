package com.physicslab.model;

public class Resposta {

    private Long id;

    private Long alunoId;

    private Long questaoId;

    private Integer alternativaMarcada;

    private Boolean correta;

    public Resposta() {
    }

    public Resposta(Long id,
                     Long alunoId,
                     Long questaoId,
                     Integer alternativaMarcada,
                     Boolean correta) {

        this.id = id;
        this.alunoId = alunoId;
        this.questaoId = questaoId;
        this.alternativaMarcada = alternativaMarcada;
        this.correta = correta;
    }

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}

    // getters e setters
}