package com.poker.pontuacao;

import org.junit.jupiter.api.Test;

import static com.poker.CartasDeTeste.de;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Testa cada estratégia sozinha: uma mão que ela reconhece e uma que não reconhece. */
class AvaliadoresDeMaoTest {

    @Test
    void royalFlush() {
        AvaliadorDeMao estrategia = new RoyalFlushAvaliador();
        assertEquals(CategoriaMao.ROYAL_FLUSH, estrategia.categoria());
        assertTrue(estrategia.reconhece(de("10c Jc Qc Kc Ac")));
        assertFalse(estrategia.reconhece(de("9c 10c Jc Qc Kc"))); // straight flush, mas não royal
        assertFalse(estrategia.reconhece(de("10c Jc Qc Kc Ae"))); // naipe diferente
    }

    @Test
    void straightFlush() {
        AvaliadorDeMao estrategia = new StraightFlushAvaliador();
        assertTrue(estrategia.reconhece(de("5p 6p 7p 8p 9p")));
        assertTrue(estrategia.reconhece(de("Ao 2o 3o 4o 5o")));
        assertFalse(estrategia.reconhece(de("5p 6p 7p 8p 9o")));
    }

    @Test
    void quadra() {
        AvaliadorDeMao estrategia = new QuadraAvaliador();
        assertTrue(estrategia.reconhece(de("9c 9o 9e 9p Kc")));
        assertFalse(estrategia.reconhece(de("9c 9o 9e Kp Kc")));
    }

    @Test
    void fullHouse() {
        AvaliadorDeMao estrategia = new FullHouseAvaliador();
        assertTrue(estrategia.reconhece(de("Kc Ko Ke 2p 2c")));
        assertFalse(estrategia.reconhece(de("Kc Ko Ke 2p 3c")));
    }

    @Test
    void flush() {
        AvaliadorDeMao estrategia = new FlushAvaliador();
        assertTrue(estrategia.reconhece(de("2c 5c 8c Jc Kc")));
        assertFalse(estrategia.reconhece(de("2c 5c 8c Jc Ko")));
    }

    @Test
    void sequencia() {
        AvaliadorDeMao estrategia = new SequenciaAvaliador();
        assertTrue(estrategia.reconhece(de("6c 7o 8e 9p 10c")));
        assertTrue(estrategia.reconhece(de("10c Jo Qe Kp Ac"))); // Ás valendo alto
        assertTrue(estrategia.reconhece(de("Ac 2o 3e 4p 5c")));  // Ás valendo baixo
        assertFalse(estrategia.reconhece(de("Qc Ko Ae 2p 3c"))); // não "dá a volta"
        assertFalse(estrategia.reconhece(de("6c 7o 8e 9p Jc")));
    }

    @Test
    void trinca() {
        AvaliadorDeMao estrategia = new TrincaAvaliador();
        assertTrue(estrategia.reconhece(de("7c 7o 7e Ap 2c")));
        assertFalse(estrategia.reconhece(de("7c 7o 8e Ap 2c")));
    }

    @Test
    void doisPares() {
        AvaliadorDeMao estrategia = new DoisParesAvaliador();
        assertTrue(estrategia.reconhece(de("Jc Jo 4e 4p Ac")));
        assertFalse(estrategia.reconhece(de("Jc Jo 4e 5p Ac")));
    }

    @Test
    void par() {
        AvaliadorDeMao estrategia = new ParAvaliador();
        assertTrue(estrategia.reconhece(de("Qc Qo 4e 7p Ac")));
        assertFalse(estrategia.reconhece(de("Qc Jo 4e 7p Ac")));
    }

    @Test
    void cartaAltaSempreReconhece() {
        AvaliadorDeMao estrategia = new CartaAltaAvaliador();
        assertEquals(1, estrategia.categoria().getPontos());
        assertTrue(estrategia.reconhece(de("2c 5o 9e Jp Kc")));
    }
}
