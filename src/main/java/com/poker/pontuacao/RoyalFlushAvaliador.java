package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Estratégia: 10, J, Q, K e A do mesmo naipe. */
public class RoyalFlushAvaliador implements AvaliadorDeMao {

    @Override
    public CategoriaMao categoria() {
        return CategoriaMao.ROYAL_FLUSH;
    }

    @Override
    public boolean reconhece(List<Carta> cartas) {
        return AnaliseDeCartas.mesmoNaipe(cartas) && AnaliseDeCartas.ehSequencia(cartas)
                && AnaliseDeCartas.maiorCartaDaSequencia(cartas) == 14;
    }
}
