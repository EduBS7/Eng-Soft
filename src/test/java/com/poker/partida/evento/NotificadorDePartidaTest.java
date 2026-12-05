package com.poker.partida.evento;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NotificadorDePartidaTest {

    private final EventoPartida evento = new EventoPartida(EventoPartida.JOGADOR_ENTROU, 1L, 2L, 2, 4);

    @Test
    void avisaTodosOsObservadores() {
        List<EventoPartida> primeiro = new ArrayList<>();
        List<EventoPartida> segundo = new ArrayList<>();
        NotificadorDePartida notificador = new NotificadorDePartida(List.of(primeiro::add, segundo::add));

        notificador.notificar(evento);

        assertEquals(List.of(evento), primeiro);
        assertEquals(List.of(evento), segundo);
    }

    @Test
    void observadorAdicionadoDepoisTambemRecebe() {
        List<EventoPartida> recebidos = new ArrayList<>();
        NotificadorDePartida notificador = new NotificadorDePartida(List.of());

        notificador.adicionar(recebidos::add);
        notificador.notificar(evento);

        assertEquals(List.of(evento), recebidos);
    }

    @Test
    void semObservadoresNaoDaErro() {
        new NotificadorDePartida(List.of()).notificar(evento);
    }

    @Test
    void logNaoDaErro() {
        new LogDePartidaObserver().atualizar(evento);
    }
}
