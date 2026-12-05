package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/**
 * A melhor mão de 5 cartas de um jogador.
 * "desempate" guarda os números usados quando dois jogadores têm o mesmo tipo de mão.
 */
public record MaoAvaliada(CategoriaMao categoria, List<Carta> cartas, List<Integer> desempate)
        implements Comparable<MaoAvaliada> {

    public int pontos() {
        return categoria.getPontos();
    }

    /** Compara primeiro o tipo de mão. Se for igual, compara os números de desempate, um por um. */
    @Override
    public int compareTo(MaoAvaliada outra) {
        if (pontos() != outra.pontos()) {
            return Integer.compare(pontos(), outra.pontos());
        }
        for (int i = 0; i < desempate.size() && i < outra.desempate.size(); i++) {
            int comparacao = Integer.compare(desempate.get(i), outra.desempate.get(i));
            if (comparacao != 0) {
                return comparacao;
            }
        }
        return 0; // empate de verdade
    }
}
