package com.physicslab.controller;

import com.physicslab.model.Aluno;
import com.physicslab.service.RankingService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ranking")
public class RankingController {

    private final RankingService service;

    public RankingController(
            RankingService service) {

        this.service = service;
    }

    @GetMapping
    public List<Aluno> ranking() {

        return service.gerarRanking();
    }
}