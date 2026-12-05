package com.poker.carta;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/** Baralho com as 52 cartas, já embaralhado quando é criado. */
public class Baralho {

    private final List<Carta> cartas = new ArrayList<>();

    public Baralho() {
        this(new SecureRandom()); // SecureRandom é mais difícil de prever que o Random comum
    }

    /** Nos testes dá pra passar um Random com semente fixa pra ter sempre a mesma ordem. */
    public Baralho(Random random) {
        for (Naipe naipe : Naipe.values()) {
            for (Valor valor : Valor.values()) {
                cartas.add(new Carta(valor, naipe));
            }
        }
        Collections.shuffle(cartas, random);
    }

    /** Tira a carta de cima do baralho. */
    public Carta comprar() {
        if (cartas.isEmpty()) {
            throw new IllegalStateException("O baralho acabou.");
        }
        return cartas.remove(cartas.size() - 1);
    }

    public int restantes() {
        return cartas.size();
    }
}
