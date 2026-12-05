package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/** Estratégia: quando não forma nada, vale a carta mais alta. Sempre reconhece. */
public class CartaAltaAvaliador implements AvaliadorDeMao {

    @Override
    public CategoriaMao categoria() {
        return CategoriaMao.CARTA_ALTA;
    }

    @Override
    public boolean reconhece(List<Carta> cartas) {
        return true;
    }
}
