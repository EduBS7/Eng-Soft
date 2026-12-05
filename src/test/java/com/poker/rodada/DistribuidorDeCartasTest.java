package com.poker.rodada;

import com.poker.carta.Baralho;
import com.poker.carta.Carta;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DistribuidorDeCartasTest {

    private final DistribuidorDeCartas distribuidor = new DistribuidorDeCartas();

    @Test
    void cadaJogadorRecebeDuasCartasEAMesaCinco() {
        Baralho baralho = new Baralho();

        Rodada rodada = distribuidor.distribuir(List.of(1L, 2L, 3L), baralho);

        assertEquals(2, rodada.getMao(1L).size());
        assertEquals(2, rodada.getMao(2L).size());
        assertEquals(2, rodada.getMao(3L).size());
        assertEquals(5, rodada.getCartasDaMesa().size());
        assertEquals(52 - 6 - 5, baralho.restantes());
    }

    @Test
    void nenhumaCartaSeRepete() {
        Rodada rodada = distribuidor.distribuir(List.of(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L));

        Set<Carta> todas = new HashSet<>(rodada.getCartasDaMesa());
        for (List<Carta> mao : rodada.getMaos().values()) {
            todas.addAll(mao);
        }
        assertEquals(10 * 2 + 5, todas.size());
    }

    @Test
    void daUmaCartaDeCadaVezEmDuasVoltas() {
        // Com a mesma semente, sabemos a ordem em que as cartas saem do baralho
        Baralho copia = new Baralho(new Random(42));
        List<Carta> ordem = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            ordem.add(copia.comprar());
        }

        Rodada rodada = distribuidor.distribuir(List.of(1L, 2L), new Baralho(new Random(42)));

        assertEquals(List.of(ordem.get(0), ordem.get(2)), rodada.getMao(1L));
        assertEquals(List.of(ordem.get(1), ordem.get(3)), rodada.getMao(2L));
    }

    @Test
    void semJogadoresDaErro() {
        assertThrows(IllegalArgumentException.class, () -> distribuidor.distribuir(List.of()));
    }

    @Test
    void jogadorForaDaRodadaNaoTemCartas() {
        Rodada rodada = distribuidor.distribuir(List.of(1L, 2L));
        assertEquals(List.of(), rodada.getMao(99L));
    }
}
