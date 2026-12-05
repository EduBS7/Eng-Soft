package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Estratégia: 5 cartas do mesmo naipe. */
public class FlushAvaliador implements AvaliadorDeMao {

    @Override
    public CategoriaMao categoria() {
        return CategoriaMao.FLUSH;
    }

    @Override
    public boolean reconhece(List<Carta> cartas) {
        return AnaliseDeCartas.mesmoNaipe(cartas);
    }
}
