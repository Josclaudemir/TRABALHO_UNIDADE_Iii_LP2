package com.physicslab.model;

public class Aluno {

    private Long id;
    private String nome;
    private Integer pontuacao;
    private Integer nivel;

    public Aluno() {
    }

    public Aluno(Long id, String nome) {
        this.id = id;
        this.nome = nome;
        this.pontuacao = 0;
        this.nivel = 1;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getPontuacao() {
        return pontuacao;
    }

    public void setPontuacao(Integer pontuacao) {
        this.pontuacao = pontuacao;
    }

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }
}