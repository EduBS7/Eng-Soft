package com.poker.rodada;

import com.poker.carta.Baralho;
import com.poker.carta.Carta;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** US13 – Distribui as cartas iniciais e as cartas da mesa. */
@Component
public class DistribuidorDeCartas {

    public static final int CARTAS_POR_JOGADOR = 2;
    public static final int CARTAS_DA_MESA = 5;

    public Rodada iniciarRodada(int numeroRodada, List<Long> idsJogadores, Baralho baralho) {
        validarJogadores(idsJogadores);
        Map<Long, List<Carta>> maos = criarMaos(idsJogadores);

        for (int volta = 0; volta < CARTAS_POR_JOGADOR; volta++) {
            for (Long id : idsJogadores) {
                maos.get(id).add(baralho.comprar());
            }
        }

        List<Carta> cartasDaMesa = new ArrayList<>();
        for (int i = 0; i < CARTAS_DA_MESA; i++) {
            cartasDaMesa.add(baralho.comprar());
        }
        return new Rodada(numeroRodada, baralho, maos, cartasDaMesa);
    }

    public Rodada distribuir(List<Long> jogadores) {
        return distribuir(jogadores, new Baralho());
    }

    public Rodada distribuir(List<Long> jogadores, Baralho baralho) {
        return iniciarRodada(1, jogadores, baralho);
    }

    private void validarJogadores(List<Long> idsJogadores) {
        if (idsJogadores == null || idsJogadores.isEmpty()) {
            throw new IllegalArgumentException("É necessário ao menos um jogador para distribuir cartas.");
        }
        if (new HashSet<>(idsJogadores).size() != idsJogadores.size()) {
            throw new IllegalArgumentException("A lista de jogadores contém ids repetidos.");
        }
    }

    private Map<Long, List<Carta>> criarMaos(List<Long> idsJogadores) {
        Map<Long, List<Carta>> maos = new LinkedHashMap<>();
        for (Long id : idsJogadores) {
            maos.put(id, new ArrayList<>(CARTAS_POR_JOGADOR));
        }
        return maos;
    }
}
