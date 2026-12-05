package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Funções de ajuda que as estratégias usam pra olhar as 5 cartas. */
public class AnaliseDeCartas {

    private AnaliseDeCartas() {
    }

    /** Conta quantas cartas tem de cada valor. Ex.: K K K 2 2 -> {13=3, 2=2}. */
    public static Map<Integer, Integer> contarPorValor(List<Carta> cartas) {
        Map<Integer, Integer> contagem = new HashMap<>();
        for (Carta carta : cartas) {
            contagem.merge(carta.valor().getPeso(), 1, Integer::sum);
        }
        return contagem;
    }

    /** Tem algum valor que aparece exatamente "quantidade" vezes? */
    public static boolean temGrupoDe(List<Carta> cartas, int quantidade) {
        return contarPorValor(cartas).containsValue(quantidade);
    }

    public static int quantidadeDePares(List<Carta> cartas) {
        int pares = 0;
        for (int vezes : contarPorValor(cartas).values()) {
            if (vezes == 2) {
                pares++;
            }
        }
        return pares;
    }

    public static boolean mesmoNaipe(List<Carta> cartas) {
        for (Carta carta : cartas) {
            if (carta.naipe() != cartas.get(0).naipe()) {
                return false;
            }
        }
        return true;
    }

    /** 5 valores seguidos. O Ás pode valer 14 (10-J-Q-K-A) ou 1 (A-2-3-4-5). */
    public static boolean ehSequencia(List<Carta> cartas) {
        Set<Integer> valores = new HashSet<>();
        int menor = 99;
        int maior = 0;
        for (Carta carta : cartas) {
            int peso = carta.valor().getPeso();
            valores.add(peso);
            menor = Math.min(menor, peso);
            maior = Math.max(maior, peso);
        }
        if (valores.size() != 5) {
            return false; // tem carta repetida, não dá sequência
        }
        return maior - menor == 4 || valores.equals(Set.of(14, 2, 3, 4, 5));
    }

    /** A carta mais alta da sequência. No A-2-3-4-5 a mais alta é o 5. */
    public static int maiorCartaDaSequencia(List<Carta> cartas) {
        Set<Integer> valores = new HashSet<>();
        for (Carta carta : cartas) {
            valores.add(carta.valor().getPeso());
        }
        if (valores.equals(Set.of(14, 2, 3, 4, 5))) {
            return 5;
        }
        int maior = 0;
        for (int valor : valores) {
            maior = Math.max(maior, valor);
        }
        return maior;
    }

    /**
     * Coloca as cartas na ordem de importância: primeiro os grupos maiores, depois os valores maiores.
     * Ex.: 2 K 9 K 5 -> K K 9 5 2 (o par de reis vem primeiro).
     */
    public static List<Carta> ordenarPorImportancia(List<Carta> cartas) {
        Map<Integer, Integer> contagem = contarPorValor(cartas);
        List<Carta> ordenadas = new ArrayList<>(cartas);
        ordenadas.sort((a, b) -> {
            int pa = a.valor().getPeso();
            int pb = b.valor().getPeso();
            if (!contagem.get(pa).equals(contagem.get(pb))) {
                return contagem.get(pb) - contagem.get(pa);
            }
            return pb - pa;
        });
        return ordenadas;
    }

    /**
     * Números usados para desempatar duas mãos do mesmo tipo.
     * Ex.: par de reis com 9, 5, 2 -> [13, 9, 5, 2]. Na sequência só importa a carta mais alta.
     */
    public static List<Integer> desempate(CategoriaMao categoria, List<Carta> cartas) {
        List<Integer> numeros = new ArrayList<>();
        if (categoria == CategoriaMao.SEQUENCIA || categoria == CategoriaMao.STRAIGHT_FLUSH
                || categoria == CategoriaMao.ROYAL_FLUSH) {
            numeros.add(maiorCartaDaSequencia(cartas));
            return numeros;
        }
        for (Carta carta : ordenarPorImportancia(cartas)) {
            int peso = carta.valor().getPeso();
            if (!numeros.contains(peso)) {
                numeros.add(peso);
            }
        }
        return numeros;
    }

    /**
     * Todas as formas de escolher 5 cartas de uma lista.
     * Com 7 cartas (2 do jogador + 5 da mesa) dá 21 combinações.
     */
    public static List<List<Carta>> combinacoesDeCinco(List<Carta> cartas) {
        List<List<Carta>> combinacoes = new ArrayList<>();
        juntar(cartas, 0, new ArrayList<>(), combinacoes);
        return combinacoes;
    }

    private static void juntar(List<Carta> cartas, int inicio, List<Carta> atual, List<List<Carta>> combinacoes) {
        if (atual.size() == 5) {
            combinacoes.add(new ArrayList<>(atual));
            return;
        }
        for (int i = inicio; i < cartas.size(); i++) {
            atual.add(cartas.get(i));
            juntar(cartas, i + 1, atual, combinacoes);
            atual.remove(atual.size() - 1);
        }
    }
}
