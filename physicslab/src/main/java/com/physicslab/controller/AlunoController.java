package com.physicslab.controller;

import com.physicslab.dto.AlunoDTO;
import com.physicslab.model.Aluno;
import com.physicslab.service.AlunoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(
            AlunoService service) {

        this.service = service;
    }

    @PostMapping
    public Aluno cadastrar(
            @RequestBody AlunoDTO dto) {

        return service.cadastrar(dto);
    }

    @GetMapping
    public List<Aluno> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public Aluno buscar(
            @PathVariable Long id) {

        return service.buscar(id);
    }
}