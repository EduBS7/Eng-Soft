package com.poker.carta;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BaralhoTest {

    @Test
    void temAs52CartasSemRepetir() {
        Baralho baralho = new Baralho();
        Set<Carta> cartas = new HashSet<>();

        for (int i = 0; i < 52; i++) {
            cartas.add(baralho.comprar());
        }

        assertEquals(52, cartas.size());
        assertEquals(0, baralho.restantes());
    }

    @Test
    void comprarDiminuiOBaralho() {
        Baralho baralho = new Baralho();
        baralho.comprar();
        assertEquals(51, baralho.restantes());
    }

    @Test
    void baralhoVazioDaErro() {
        Baralho baralho = new Baralho();
        for (int i = 0; i < 52; i++) {
            baralho.comprar();
        }
        assertThrows(IllegalStateException.class, baralho::comprar);
    }

    @Test
    void mesmaSementeDaMesmaOrdemESementesDiferentesEmbaralhamDiferente() {
        assertEquals(new Baralho(new Random(7)).comprar(), new Baralho(new Random(7)).comprar());

        String ordem1 = "";
        String ordem2 = "";
        Baralho b1 = new Baralho(new Random(1));
        Baralho b2 = new Baralho(new Random(2));
        for (int i = 0; i < 10; i++) {
            ordem1 += b1.comprar();
            ordem2 += b2.comprar();
        }
        assertNotEquals(ordem1, ordem2);
    }

    @Test
    void cartaApareceComoTexto() {
        assertEquals("A♠", new Carta(Valor.AS, Naipe.ESPADAS).toString());
        assertEquals("10♥", new Carta(Valor.DEZ, Naipe.COPAS).toString());
    }
}
