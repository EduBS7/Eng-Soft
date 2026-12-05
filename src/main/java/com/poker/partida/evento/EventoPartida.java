package com.poker.partida.evento;

import com.poker.partida.Partida;

/**
 * Uma coisa que aconteceu na mesa e que os observadores ficam sabendo.
 * Tipos usados: JOGADOR_ENTROU e MESA_LOTADA.
 */
public record EventoPartida(String tipo, Long idPartida, Long idJogador, int jogadoresNaMesa, int maxJogadores) {

    public static final String JOGADOR_ENTROU = "JOGADOR_ENTROU";
    public static final String MESA_LOTADA = "MESA_LOTADA";

    /** Monta o evento já pegando os dados da mesa. */
    public EventoPartida(String tipo, Partida partida, Long idJogador) {
        this(tipo, partida.getId(), idJogador, partida.getQuantidadeJogadores(), partida.getMaxJogadores());
    }
}
