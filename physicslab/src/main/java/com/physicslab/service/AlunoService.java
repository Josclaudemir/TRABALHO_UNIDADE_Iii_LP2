package com.physicslab.service;

import com.physicslab.dto.AlunoDTO;
import com.physicslab.model.Aluno;
import com.physicslab.repository.AlunoRepository;
import com.physicslab.util.IdGenerator;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public Aluno cadastrar(AlunoDTO dto) {

        Aluno aluno = new Aluno(
                IdGenerator.nextId(),
                dto.nome()
        );

        repository.salvar(aluno);

        return aluno;
    }

    public List<Aluno> listar() {
        return repository.listarTodos();
    }

    public Aluno buscar(Long id) {
        return repository
                .buscarPorId(id)
                .orElseThrow(() ->
                        new RuntimeException("Aluno não encontrado"));
    }

    public void adicionarPontuacao(Long alunoId, int pontos) {

        Aluno aluno = buscar(alunoId);

        aluno.setPontuacao(
                aluno.getPontuacao() + pontos
        );

        aluno.setNivel(
                calcularNivel(aluno.getPontuacao())
        );

        repository.salvar(aluno);
    }

    private Integer calcularNivel(Integer pontos) {

        return (pontos / 100) + 1;
    }
}