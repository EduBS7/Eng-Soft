package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Estratégia: uma trinca e um par. */
public class FullHouseAvaliador implements AvaliadorDeMao {

    @Override
    public CategoriaMao categoria() {
        return CategoriaMao.FULL_HOUSE;
    }

    @Override
    public boolean reconhece(List<Carta> cartas) {
        return AnaliseDeCartas.temGrupoDe(cartas, 3) && AnaliseDeCartas.temGrupoDe(cartas, 2);
    }
}
