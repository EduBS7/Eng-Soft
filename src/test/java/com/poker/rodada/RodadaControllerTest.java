package com.poker.rodada;

import com.poker.CenarioDeTeste;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RodadaControllerTest {

    @Test
    void mostraAMaoEOResultadoComoTexto() {
        CenarioDeTeste cenario = new CenarioDeTeste();
        Long ana = cenario.novoJogador("Ana");
        Long bruno = cenario.novoJogador("Bruno");
        Long mesa = cenario.fachada.criarPartida(ana, "Mesa", 4).getId();
        cenario.fachada.entrarNaPartida(mesa, bruno);
        cenario.fachada.iniciarPartida(mesa, ana);
        RodadaController controller = new RodadaController(cenario.fachada);

        RodadaController.MinhaMao mao = controller.minhaMao(mesa, ana);
        assertEquals(2, mao.cartas().size());

        RodadaController.Resultado resultado = controller.apurar(mesa, ana);
        assertEquals(5, resultado.cartasDaMesa().size());
        assertEquals(2, resultado.placar().size());
        assertEquals(5, resultado.placar().get(0).melhorMao().size());
        assertTrue(resultado.placar().get(0).venceu());
    }
}
