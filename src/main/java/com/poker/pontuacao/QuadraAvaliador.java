package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Estratégia: 4 cartas do mesmo valor. */
public class QuadraAvaliador implements AvaliadorDeMao {

    @Override
    public CategoriaMao categoria() {
        return CategoriaMao.QUADRA;
    }

    @Override
    public boolean reconhece(List<Carta> cartas) {
        return AnaliseDeCartas.temGrupoDe(cartas, 4);
    }
}
