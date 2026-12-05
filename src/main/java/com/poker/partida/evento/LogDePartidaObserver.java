package com.poker.partida.evento;

import org.springframework.stereotype.Component;

/** Observador que escreve no console o que aconteceu na mesa. */
@Component
public class LogDePartidaObserver implements PartidaObserver {

    @Override
    public void atualizar(EventoPartida evento) {
        System.out.println("Mesa " + evento.idPartida() + ": " + evento.tipo()
                + " (jogador " + evento.idJogador() + ", "
                + evento.jogadoresNaMesa() + "/" + evento.maxJogadores() + " lugares)");
    }
}
