package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Estratégia: 5 cartas seguidas do mesmo naipe. */
public class StraightFlushAvaliador implements AvaliadorDeMao {

    @Override
    public CategoriaMao categoria() {
        return CategoriaMao.STRAIGHT_FLUSH;
    }

    @Override
    public boolean reconhece(List<Carta> cartas) {
        return AnaliseDeCartas.mesmoNaipe(cartas) && AnaliseDeCartas.ehSequencia(cartas);
    }
}
