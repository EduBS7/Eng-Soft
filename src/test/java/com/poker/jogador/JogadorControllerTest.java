package com.poker.jogador;

import com.poker.CenarioDeTeste;
import com.poker.comum.ApiException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JogadorControllerTest {

    private final CenarioDeTeste cenario = new CenarioDeTeste();
    private final JogadorController controller = new JogadorController(cenario.fachada);

    @Test
    void cadastroDevolveOIdDoJogador() {
        JogadorController.JogadorCriado resposta =
                controller.cadastrar(new CadastroJogadorRequest("Ana", "ana@email.com", "senhaForte1"));

        assertEquals(1L, resposta.id());
    }

    @Test
    void cadastroComEmailRepetidoDaErro() {
        controller.cadastrar(new CadastroJogadorRequest("Ana", "ana@email.com", "senhaForte1"));

        assertThrows(ApiException.class,
                () -> controller.cadastrar(new CadastroJogadorRequest("Ana", "ana@email.com", "senhaForte1")));
    }
}
