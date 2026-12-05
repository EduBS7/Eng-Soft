package com.poker.pontuacao;

import com.poker.carta.Carta;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.poker.CartasDeTeste.de;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ApuradorDeRodadaTest {

    private final ApuradorDeRodada apurador = new ApuradorDeRodada();

    private CategoriaMao tipo(String sete) {
        return apurador.melhorMao(de(sete)).categoria();
    }

    @Test
    void reconheceCadaTipoComSeteCartas() {
        assertEquals(CategoriaMao.ROYAL_FLUSH, tipo("10c Jc Qc Kc Ac 2o 3e"));
        assertEquals(CategoriaMao.STRAIGHT_FLUSH, tipo("9c 10c Jc Qc Kc 2o 3e"));
        assertEquals(CategoriaMao.QUADRA, tipo("9c 9o 9e 9p Kc 2o 3e"));
        assertEquals(CategoriaMao.FULL_HOUSE, tipo("Kc Ko Ke 2p 2c 9o 3e"));
        assertEquals(CategoriaMao.FLUSH, tipo("2c 5c 8c Jc Kc 3o 4e"));
        assertEquals(CategoriaMao.SEQUENCIA, tipo("Ac 2o 3e 4c 5p 9o Ke"));
        assertEquals(CategoriaMao.TRINCA, tipo("7c 7o 7e Ap 2c 9o 4e"));
        assertEquals(CategoriaMao.DOIS_PARES, tipo("Jc Jo 4e 4p Ac 9o 2e"));
        assertEquals(CategoriaMao.PAR, tipo("Ac Ao 7e 8c 9p Jo 2e"));
        assertEquals(CategoriaMao.CARTA_ALTA, tipo("2c 5o 9e Jp Kc 3o 7e"));
    }

    @Test
    void escolheAMelhorCombinacao() {
        // tem trinca de 7 e também flush de copas: o flush vale mais
        MaoAvaliada mao = apurador.melhorMao(de("7c 7o 7e 2c 9c Jc Kc"));
        assertEquals(CategoriaMao.FLUSH, mao.categoria());
        assertEquals(de("Kc Jc 9c 7c 2c"), mao.cartas());
    }

    @Test
    void comTresParesFicaComOsDoisMaioresEOMelhorKicker() {
        MaoAvaliada mao = apurador.melhorMao(de("Ac Ao Ke Kp 2c 2o 9e"));
        assertEquals(CategoriaMao.DOIS_PARES, mao.categoria());
        assertEquals(List.of(14, 13, 9), mao.desempate());
    }

    @Test
    void vencedorUnico() {
        ResultadoRodada resultado = apurar("Kc 7o 4e 9p 2c",
                1L, "Ac Ae",   // par de ases
                2L, "Qc Jo");  // carta alta
        assertEquals(List.of(1L), resultado.vencedores());
        assertFalse(resultado.empate());
        assertEquals(1L, resultado.placar().get(0).idJogador()); // placar começa pelo melhor
        assertEquals(2, resultado.placar().get(0).pontos());
    }

    @Test
    void kickerDesempata() {
        // os dois têm par de reis; quem tem o Ás ao lado ganha
        ResultadoRodada resultado = apurar("Kc 7o 4e 9p 2c",
                1L, "Ko Ao",
                2L, "Ke Qe");
        assertEquals(List.of(1L), resultado.vencedores());
    }

    @Test
    void empateQuandoAsMaosSaoIguais() {
        // a melhor mão está toda na mesa: todo mundo empata
        ResultadoRodada resultado = apurar("10c Jc Qc Kc Ac",
                1L, "2o 3o",
                2L, "4e 5e");
        assertEquals(List.of(1L, 2L), resultado.vencedores());
        assertTrue(resultado.empate());
    }

    @Test
    void sequenciaComAsBaixoPerdeParaSequenciaAte6() {
        ResultadoRodada resultado = apurar("2c 3o 4e 5p Kc",
                1L, "Ao Jo",   // A-2-3-4-5
                2L, "6e Qe");  // 2-3-4-5-6
        assertEquals(List.of(2L), resultado.vencedores());
    }

    @Test
    void fullHouseGanhaDeFlush() {
        ResultadoRodada resultado = apurar("Kc 9c 4c Ko 2e",
                1L, "Ac 7c",   // flush de copas
                2L, "Ke 4o");  // full house de reis com 4
        assertEquals(List.of(2L), resultado.vencedores());
        assertEquals(CategoriaMao.FULL_HOUSE, resultado.placar().get(0).mao().categoria());
    }

    @Test
    void usaSoAsEstrategiasQueRecebeu() {
        // Sem a estratégia de par, um par vira só "carta alta". Prova que o apurador não tem regra própria.
        ApuradorDeRodada semPar = new ApuradorDeRodada(List.of(new CartaAltaAvaliador(), new FlushAvaliador()));
        assertEquals(CategoriaMao.CARTA_ALTA, semPar.melhorMao(de("Ac Ao 7e 8c 9p Jo 2e")).categoria());
    }

    @Test
    void semNenhumaEstrategiaQueSirvaDaErro() {
        ApuradorDeRodada soFlush = new ApuradorDeRodada(List.of(new FlushAvaliador()));
        assertThrows(IllegalStateException.class, () -> soFlush.melhorMao(de("Ac Ao 7e 8c 9p Jo 2e")));
    }

    @Test
    void menosDeCincoCartasDaErro() {
        assertThrows(IllegalArgumentException.class, () -> apurador.melhorMao(de("Ac Ao 7e")));
    }

    private ResultadoRodada apurar(String mesa, Long id1, String cartas1, Long id2, String cartas2) {
        Map<Long, List<Carta>> maos = new LinkedHashMap<>();
        maos.put(id1, de(cartas1));
        maos.put(id2, de(cartas2));
        return apurador.apurar(maos, de(mesa));
    }
}
