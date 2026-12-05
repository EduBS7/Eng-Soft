package com.poker.rodada;

import com.poker.carta.Baralho;
import com.poker.carta.Carta;
import com.poker.pontuacao.ResultadoRodada;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Rodada {

    private final int numero;
    private final Baralho baralho;
    private final Map<Long, List<Carta>> maos;
    private final List<Carta> cartasDaMesa;
    private ResultadoRodada resultado;

    Rodada(int numero, Baralho baralho, Map<Long, List<Carta>> maos) {
        this(numero, baralho, maos, List.of());
    }

    public Rodada(Map<Long, List<Carta>> maos, List<Carta> cartasDaMesa) {
        this(1, null, maos, cartasDaMesa);
    }

    Rodada(int numero, Baralho baralho, Map<Long, List<Carta>> maos,
           List<Carta> cartasDaMesa) {
        this.numero = numero;
        this.baralho = baralho;
        this.maos = Collections.unmodifiableMap(maos);
        this.cartasDaMesa = List.copyOf(cartasDaMesa);
    }

    public int getNumero() {
        return numero;
    }

    public List<Carta> getMao(Long idJogador) {
        List<Carta> mao = maos.get(idJogador);
        return mao == null ? List.of() : List.copyOf(mao);
    }

    public Map<Long, List<Carta>> getMaos() {
        return Collections.unmodifiableMap(maos);
    }

    public List<Carta> getCartasDaMesa() {
        return cartasDaMesa;
    }

    public int getCartasRestantesNoBaralho() {
        return baralho == null ? 0 : baralho.restantes();
    }

    public ResultadoRodada getResultado() {
        return resultado;
    }

    public void setResultado(ResultadoRodada resultado) {
        this.resultado = resultado;
    }
}
