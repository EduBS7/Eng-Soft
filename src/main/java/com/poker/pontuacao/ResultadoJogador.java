package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Uma linha do placar: as cartas do jogador e a melhor mão que ele conseguiu. */
public record ResultadoJogador(Long idJogador, List<Carta> cartasFechadas, MaoAvaliada mao) {

    public int pontos() {
        return mao.pontos();
    }
}
