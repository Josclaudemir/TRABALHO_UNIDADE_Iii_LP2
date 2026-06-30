package com.physicslab.controller;

import com.physicslab.dto.QuestaoDTO;
import com.physicslab.model.Questao;
import com.physicslab.service.QuestaoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questoes")
public class QuestaoController {

    private final QuestaoService service;

    public QuestaoController(
            QuestaoService service) {

        this.service = service;
    }

    @PostMapping
    public Questao cadastrar(
            @RequestBody QuestaoDTO dto) {

        return service.cadastrar(dto);
    }

    @GetMapping
    public List<Questao> listar() {

        return service.listar();
    }

    @GetMapping("/{id}")
    public Questao buscar(
            @PathVariable Long id) {

        return service.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void remover(
            @PathVariable Long id) {

        service.remover(id);
    }
}