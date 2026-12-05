package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Estratégia: dois pares diferentes. */
public class DoisParesAvaliador implements AvaliadorDeMao {

    @Override
    public CategoriaMao categoria() {
        return CategoriaMao.DOIS_PARES;
    }

    @Override
    public boolean reconhece(List<Carta> cartas) {
        return AnaliseDeCartas.quantidadeDePares(cartas) == 2;
    }
}
