package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.List;

/**
 * PADRÃO STRATEGY – a interface das estratégias.
 * Cada classe que implementa esta interface sabe reconhecer UM tipo de mão (par, trinca, flush...).
 */
public interface AvaliadorDeMao {

    /** Qual tipo de mão esta estratégia reconhece. */
    CategoriaMao categoria();

    /** Responde se as 5 cartas formam esse tipo de mão. */
    boolean reconhece(List<Carta> cincoCartas);
}
