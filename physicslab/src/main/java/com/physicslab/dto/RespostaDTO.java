package com.physicslab.dto;

public record RespostaDTO(
        Long alunoId,
        Long questaoId,
        Integer alternativaMarcada
) {
}