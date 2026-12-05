package com.poker.pontuacao;

/** Os 10 tipos de mão do pôquer. Quanto mais forte, mais pontos. */
public enum CategoriaMao {
    CARTA_ALTA(1, "Carta alta"),
    PAR(2, "Par"),
    DOIS_PARES(3, "Dois pares"),
    TRINCA(4, "Trinca"),
    SEQUENCIA(5, "Sequência"),
    FLUSH(6, "Flush"),
    FULL_HOUSE(7, "Full house"),
    QUADRA(8, "Quadra"),
    STRAIGHT_FLUSH(9, "Straight flush"),
    ROYAL_FLUSH(10, "Royal flush");

    private final int pontos;
    private final String nome;

    CategoriaMao(int pontos, String nome) {
        this.pontos = pontos;
        this.nome = nome;
    }

    public int getPontos() {
        return pontos;
    }

    public String getNome() {
        return nome;
    }
}
