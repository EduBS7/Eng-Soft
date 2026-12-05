package com.poker.rodada;

import com.poker.carta.Carta;
import com.poker.pontuacao.ResultadoRodada;

import java.util.List;
import java.util.Map;

/**
 * Uma rodada: as 2 cartas de cada jogador e as 5 cartas da mesa.
 * Depois que a rodada é apurada, o resultado fica guardado aqui também.
 */
public class Rodada {

    private final Map<Long, List<Carta>> maos;   // id do jogador -> cartas dele
    private final List<Carta> cartasDaMesa;
    private ResultadoRodada resultado;

    public Rodada(Map<Long, List<Carta>> maos, List<Carta> cartasDaMesa) {
        this.maos = maos;
        this.cartasDaMesa = cartasDaMesa;
    }

    /** Cartas de um jogador (lista vazia se ele não está na rodada). */
    public List<Carta> getMao(Long idJogador) {
        return maos.getOrDefault(idJogador, List.of());
    }

    public Map<Long, List<Carta>> getMaos() {
        return maos;
    }

    public List<Carta> getCartasDaMesa() {
        return cartasDaMesa;
    }

    public ResultadoRodada getResultado() {
        return resultado;
    }

    public void setResultado(ResultadoRodada resultado) {
        this.resultado = resultado;
    }
}
