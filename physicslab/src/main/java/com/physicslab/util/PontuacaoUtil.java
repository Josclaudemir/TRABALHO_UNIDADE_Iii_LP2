package com.physicslab.util;

import com.physicslab.model.enums.Dificuldade;

public class PontuacaoUtil {

    public static Integer calcularPontos(
            Dificuldade dificuldade
    ) {

        return switch (dificuldade) {

            case FACIL -> 10;

            case MEDIO -> 20;

            case DIFICIL -> 30;
        };
    }
}