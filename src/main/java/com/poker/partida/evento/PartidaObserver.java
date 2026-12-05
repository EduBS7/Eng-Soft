package com.poker.partida.evento;

/**
 * PADRÃO OBSERVER – o "observador".
 * Toda classe que quiser saber o que acontece na mesa implementa esta interface.
 */
public interface PartidaObserver {

    void atualizar(EventoPartida evento);
}
