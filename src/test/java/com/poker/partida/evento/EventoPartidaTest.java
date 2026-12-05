package com.poker.partida.evento;

import com.poker.partida.Partida;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EventoPartidaTest {

    @Test
    void pegaOsDadosDaMesa() {
        Partida partida = new Partida(7L, "Mesa", 1L, 4);
        partida.adicionarJogador(2L);

        EventoPartida evento = new EventoPartida(EventoPartida.JOGADOR_ENTROU, partida, 2L);

        assertEquals(new EventoPartida("JOGADOR_ENTROU", 7L, 2L, 2, 4), evento);
    }
}
