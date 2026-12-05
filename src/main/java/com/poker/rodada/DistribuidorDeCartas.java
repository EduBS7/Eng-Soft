package com.poker.rodada;

import com.poker.carta.Baralho;
import com.poker.carta.Carta;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * US13 – Distribuição de cartas.
 * Regra do Texas Hold'em: cada jogador recebe 2 cartas, uma de cada vez (duas voltas na mesa),
 * e depois saem as 5 cartas da mesa.
 */
public class DistribuidorDeCartas {

    public static final int CARTAS_POR_JOGADOR = 2;
    public static final int CARTAS_DA_MESA = 5;

    public Rodada distribuir(List<Long> jogadores) {
        return distribuir(jogadores, new Baralho());
    }

    public Rodada distribuir(List<Long> jogadores, Baralho baralho) {
        if (jogadores.isEmpty()) {
            throw new IllegalArgumentException("Não tem jogador para receber cartas.");
        }

        // LinkedHashMap mantém a ordem em que os jogadores sentaram
        Map<Long, List<Carta>> maos = new LinkedHashMap<>();
        for (Long jogador : jogadores) {
            maos.put(jogador, new ArrayList<>());
        }

        for (int volta = 1; volta <= CARTAS_POR_JOGADOR; volta++) {
            for (Long jogador : jogadores) {
                maos.get(jogador).add(baralho.comprar());
            }
        }

        List<Carta> cartasDaMesa = new ArrayList<>();
        for (int i = 0; i < CARTAS_DA_MESA; i++) {
            cartasDaMesa.add(baralho.comprar());
        }

        return new Rodada(maos, cartasDaMesa);
    }
}
