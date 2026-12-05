package com.poker.carta;

public enum Valor {
    DOIS("2"), TRES("3"), QUATRO("4"), CINCO("5"), SEIS("6"), SETE("7"), OITO("8"),
    NOVE("9"), DEZ("10"), VALETE("J"), DAMA("Q"), REI("K"), AS("A");

    private final String simbolo;

    Valor(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public int getPeso() {
        return switch (this) {
            case DOIS -> 2;
            case TRES -> 3;
            case QUATRO -> 4;
            case CINCO -> 5;
            case SEIS -> 6;
            case SETE -> 7;
            case OITO -> 8;
            case NOVE -> 9;
            case DEZ -> 10;
            case VALETE -> 11;
            case DAMA -> 12;
            case REI -> 13;
            case AS -> 14;
        };
    }
}
