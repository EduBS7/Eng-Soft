package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Resultado da rodada. O placar vem do melhor para o pior. Se tiver mais de um vencedor, deu empate. */
public record ResultadoRodada(List<Carta> cartasDaMesa, List<ResultadoJogador> placar, List<Long> vencedores) {

    public boolean empate() {
        return vencedores.size() > 1;
    }
}
