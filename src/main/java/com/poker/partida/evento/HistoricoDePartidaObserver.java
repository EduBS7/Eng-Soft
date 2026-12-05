package com.poker.partida.evento;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Observador que guarda os eventos de cada mesa, pra gente poder consultar depois. */
@Component
public class HistoricoDePartidaObserver implements PartidaObserver {

    private final Map<Long, List<EventoPartida>> eventosPorMesa = new HashMap<>();

    @Override
    public synchronized void atualizar(EventoPartida evento) {
        eventosPorMesa.computeIfAbsent(evento.idPartida(), id -> new ArrayList<>()).add(evento);
    }

    public synchronized List<EventoPartida> eventosDaMesa(Long idPartida) {
        return new ArrayList<>(eventosPorMesa.getOrDefault(idPartida, List.of()));
    }
}
