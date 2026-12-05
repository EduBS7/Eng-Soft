package com.poker.carta;

public enum Naipe {
    PAUS("♣"),
    OUROS("♦"),
    COPAS("♥"),
    ESPADAS("♠");

    private final String simbolo;

    Naipe(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }
}
