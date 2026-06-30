package com.physicslab.controller;

import com.physicslab.dto.RespostaDTO;
import com.physicslab.model.Resposta;
import com.physicslab.service.RespostaService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/respostas")
public class RespostaController {

    private final RespostaService service;

    public RespostaController(
            RespostaService service) {

        this.service = service;
    }

    @PostMapping
    public Resposta responder(
            @RequestBody RespostaDTO dto) {

        return service.responder(dto);
    }
}