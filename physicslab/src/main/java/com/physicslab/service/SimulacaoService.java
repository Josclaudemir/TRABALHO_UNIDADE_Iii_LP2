package com.physicslab.service;

import com.physicslab.model.Simulacao;
import org.springframework.stereotype.Service;

@Service
public class SimulacaoService {

    public Simulacao calcularMRU(
            Double velocidade,
            Double tempo
    ) {

        Double deslocamento =
                velocidade * tempo;

        return new Simulacao(
                velocidade,
                0.0,
                tempo,
                deslocamento
        );
    }

    public Simulacao calcularMRUV(
            Double velocidadeInicial,
            Double aceleracao,
            Double tempo
    ) {

        Double deslocamento =
                velocidadeInicial * tempo +
                (aceleracao * Math.pow(tempo, 2))/2;

        return new Simulacao(
                velocidadeInicial,
                aceleracao,
                tempo,
                deslocamento
        );
    }
}