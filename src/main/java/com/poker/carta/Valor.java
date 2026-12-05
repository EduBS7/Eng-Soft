package com.poker.carta;

/** Os valores das cartas, do menor (2) para o maior (Ás). */
public enum Valor {
    DOIS("2", 2), TRES("3", 3), QUATRO("4", 4), CINCO("5", 5), SEIS("6", 6), SETE("7", 7),
    OITO("8", 8), NOVE("9", 9), DEZ("10", 10), VALETE("J", 11), DAMA("Q", 12), REI("K", 13), AS("A", 14);

    private final String simbolo;
    private final int peso; // usado pra comparar as cartas

    Valor(String simbolo, int peso) {
        this.simbolo = simbolo;
        this.peso = peso;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public int getPeso() {
        return peso;
    }
}
