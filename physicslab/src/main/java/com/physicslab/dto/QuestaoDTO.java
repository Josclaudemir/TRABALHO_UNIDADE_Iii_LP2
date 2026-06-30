package com.physicslab.dto;

import com.physicslab.model.enums.AssuntoFisica;
import com.physicslab.model.enums.Dificuldade;

import java.util.List;

public record QuestaoDTO(
        String enunciado,
        List<String> alternativas,
        Integer alternativaCorreta,
        Dificuldade dificuldade,
        AssuntoFisica assunto
) {
}