package com.poker.partida.evento;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * PADRÃO OBSERVER – o "sujeito" (quem avisa).
 * Guarda a lista de observadores e avisa todos quando acontece alguma coisa na mesa.
 * O Spring já entrega aqui todas as classes com @Component que implementam PartidaObserver.
 */
@Component
public class NotificadorDePartida {

    private final List<PartidaObserver> observadores = new ArrayList<>();

    public NotificadorDePartida(List<PartidaObserver> observadores) {
        this.observadores.addAll(observadores);
    }

    public void adicionar(PartidaObserver observador) {
        observadores.add(observador);
    }

    public void notificar(EventoPartida evento) {
        for (PartidaObserver observador : observadores) {
            observador.atualizar(evento);
        }
    }
}
