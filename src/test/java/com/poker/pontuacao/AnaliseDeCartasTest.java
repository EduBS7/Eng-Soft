package com.poker.pontuacao;

import org.junit.jupiter.api.Test;

import java.util.List;

import static com.poker.CartasDeTeste.de;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AnaliseDeCartasTest {

    @Test
    void seteCartasDao21CombinacoesDeCinco() {
        assertEquals(21, AnaliseDeCartas.combinacoesDeCinco(de("2c 3c 4c 5c 6c 7c 8c")).size());
        assertEquals(1, AnaliseDeCartas.combinacoesDeCinco(de("2c 3c 4c 5c 6c")).size());
    }

    @Test
    void naSequenciaComAsBaixoAMaiorCartaEhO5() {
        assertEquals(5, AnaliseDeCartas.maiorCartaDaSequencia(de("Ac 2o 3e 4p 5c")));
        assertEquals(14, AnaliseDeCartas.maiorCartaDaSequencia(de("10c Jo Qe Kp Ac")));
    }

    @Test
    void ordenaGruposPrimeiro() {
        assertEquals(de("Kc Ko 9e 5p 2c"), AnaliseDeCartas.ordenarPorImportancia(de("2c Kc 9e Ko 5p")));
    }

    @Test
    void numerosDeDesempate() {
        assertEquals(List.of(13, 9, 5, 2), AnaliseDeCartas.desempate(CategoriaMao.PAR, de("2c Kc 9e Ko 5p")));
        assertEquals(List.of(3, 12), AnaliseDeCartas.desempate(CategoriaMao.FULL_HOUSE, de("Qc 3o Qe 3p 3c")));
        assertEquals(List.of(5), AnaliseDeCartas.desempate(CategoriaMao.SEQUENCIA, de("Ac 2o 3e 4p 5c")));
    }

    @Test
    void contaPares() {
        assertEquals(2, AnaliseDeCartas.quantidadeDePares(de("Jc Jo 4e 4p Ac")));
        assertEquals(1, AnaliseDeCartas.quantidadeDePares(de("Kc Ko Ke 2p 2c")));
    }
}
