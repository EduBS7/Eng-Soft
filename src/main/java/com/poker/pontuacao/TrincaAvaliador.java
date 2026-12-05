package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Estratégia: 3 cartas do mesmo valor. */
public class TrincaAvaliador implements AvaliadorDeMao {

    @Override
    public CategoriaMao categoria() {
        return CategoriaMao.TRINCA;
    }

    @Override
    public boolean reconhece(List<Carta> cartas) {
        return AnaliseDeCartas.temGrupoDe(cartas, 3);
    }
}
