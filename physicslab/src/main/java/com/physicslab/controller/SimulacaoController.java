package com.physicslab.controller;

import com.physicslab.model.Simulacao;
import com.physicslab.service.SimulacaoService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulacoes")
public class SimulacaoController {

    private final SimulacaoService service;

    public SimulacaoController(
            SimulacaoService service) {

        this.service = service;
    }

    @GetMapping("/mru")
    public Simulacao calcularMRU(

            @RequestParam Double velocidade,
            @RequestParam Double tempo) {

        return service.calcularMRU(
                velocidade,
                tempo
        );
    }

    @GetMapping("/mruv")
    public Simulacao calcularMRUV(

            @RequestParam Double velocidade,

            @RequestParam Double aceleracao,

            @RequestParam Double tempo) {

        return service.calcularMRUV(
                velocidade,
                aceleracao,
                tempo
        );
    }
}