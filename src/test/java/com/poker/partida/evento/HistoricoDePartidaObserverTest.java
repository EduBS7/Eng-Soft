package com.poker.partida.evento;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HistoricoDePartidaObserverTest {

    @Test
    void guardaOsEventosSeparadosPorMesa() {
        HistoricoDePartidaObserver historico = new HistoricoDePartidaObserver();
        EventoPartida mesa1Entrou = new EventoPartida(EventoPartida.JOGADOR_ENTROU, 1L, 2L, 2, 3);
        EventoPartida mesa2Entrou = new EventoPartida(EventoPartida.JOGADOR_ENTROU, 2L, 5L, 2, 3);
        EventoPartida mesa1Lotou = new EventoPartida(EventoPartida.MESA_LOTADA, 1L, 3L, 3, 3);

        historico.atualizar(mesa1Entrou);
        historico.atualizar(mesa2Entrou);
        historico.atualizar(mesa1Lotou);

        assertEquals(List.of(mesa1Entrou, mesa1Lotou), historico.eventosDaMesa(1L));
        assertEquals(List.of(mesa2Entrou), historico.eventosDaMesa(2L));
    }

    @Test
    void mesaSemEventosDevolveListaVazia() {
        assertEquals(List.of(), new HistoricoDePartidaObserver().eventosDaMesa(7L));
    }

    @Test
    void mexerNaListaDevolvidaNaoMudaOHistorico() {
        HistoricoDePartidaObserver historico = new HistoricoDePartidaObserver();
        historico.atualizar(new EventoPartida(EventoPartida.JOGADOR_ENTROU, 1L, 2L, 2, 3));

        historico.eventosDaMesa(1L).clear();

        assertEquals(1, historico.eventosDaMesa(1L).size());
    }
}
