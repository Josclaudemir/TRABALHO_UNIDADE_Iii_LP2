package com.physicslab.model;

public class Simulacao {

    private Double velocidade;

    private Double aceleracao;

    private Double tempo;

    private Double deslocamento;

    public Simulacao() {
    }

    public Simulacao(Double velocidade,
                     Double aceleracao,
                     Double tempo,
                     Double deslocamento) {

        this.velocidade = velocidade;
        this.aceleracao = aceleracao;
        this.tempo = tempo;
        this.deslocamento = deslocamento;
    }

    // getters e setters
}