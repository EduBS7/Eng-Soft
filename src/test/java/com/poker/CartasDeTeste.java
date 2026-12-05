package com.poker;

import com.poker.carta.Carta;
import com.poker.carta.Naipe;
import com.poker.carta.Valor;

import java.util.ArrayList;
import java.util.List;

/**
 * Cria cartas a partir de texto pra facilitar os testes.
 * Valor: 2 a 10, J, Q, K, A. Naipe: c (copas), o (ouros), e (espadas), p (paus).
 * Ex.: CartasDeTeste.de("Ae Kc 10o") = Ás de espadas, Rei de copas, 10 de ouros.
 */
public class CartasDeTeste {

    public static List<Carta> de(String texto) {
        List<Carta> cartas = new ArrayList<>();
        for (String pedaco : texto.trim().split(" +")) {
            cartas.add(carta(pedaco));
        }
        return cartas;
    }

    public static Carta carta(String texto) {
        String simbolo = texto.substring(0, texto.length() - 1);
        char letraDoNaipe = texto.charAt(texto.length() - 1);

        Valor valor = null;
        for (Valor v : Valor.values()) {
            if (v.getSimbolo().equals(simbolo)) {
                valor = v;
            }
        }
        Naipe naipe = switch (letraDoNaipe) {
            case 'c' -> Naipe.COPAS;
            case 'o' -> Naipe.OUROS;
            case 'e' -> Naipe.ESPADAS;
            case 'p' -> Naipe.PAUS;
            default -> null;
        };
        if (valor == null || naipe == null) {
            throw new IllegalArgumentException("Carta inválida: " + texto);
        }
        return new Carta(valor, naipe);
    }
}
