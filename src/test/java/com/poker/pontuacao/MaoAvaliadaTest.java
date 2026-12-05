package com.poker.pontuacao;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MaoAvaliadaTest {

    private MaoAvaliada mao(CategoriaMao categoria, Integer... desempate) {
        return new MaoAvaliada(categoria, List.of(), List.of(desempate));
    }

    @Test
    void tipoDeMaoMaisForteGanha() {
        assertTrue(mao(CategoriaMao.FLUSH, 7).compareTo(mao(CategoriaMao.SEQUENCIA, 14)) > 0);
    }

    @Test
    void mesmoTipoDesempataPelosValores() {
        assertTrue(mao(CategoriaMao.PAR, 13, 14).compareTo(mao(CategoriaMao.PAR, 13, 12)) > 0);
        assertTrue(mao(CategoriaMao.PAR, 10, 14).compareTo(mao(CategoriaMao.PAR, 11, 2)) < 0);
    }

    @Test
    void tudoIgualEhEmpate() {
        assertEquals(0, mao(CategoriaMao.TRINCA, 7, 9, 2).compareTo(mao(CategoriaMao.TRINCA, 7, 9, 2)));
    }

    @Test
    void pontosVemDoTipoDeMao() {
        assertEquals(7, mao(CategoriaMao.FULL_HOUSE).pontos());
    }
}
