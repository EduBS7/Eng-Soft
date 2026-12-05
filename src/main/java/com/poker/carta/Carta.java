package com.poker.carta;

public record Carta(Valor valor, Naipe naipe) {

    /** Mostra a carta assim: "A♠", "10♥". */
    @Override
    public String toString() {
        return valor.getSimbolo() + naipe.getSimbolo();
    }
}
