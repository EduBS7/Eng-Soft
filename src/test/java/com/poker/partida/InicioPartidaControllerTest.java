package com.poker.partida;

import com.poker.fachada.PokerFacade;
import com.poker.rodada.Rodada;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Testa só o controller: a fachada é simulada, então não precisa subir o Spring. */
class InicioPartidaControllerTest {

    @Test
    void iniciarChamaAFachadaEMontaAResposta() {
        PokerFacade fachada = mock(PokerFacade.class);
        Rodada rodada = mock(Rodada.class);
        when(rodada.getNumero()).thenReturn(1);

        Partida partida = new Partida(7L, "Mesa", 1L, 4);
        partida.adicionarJogador(2L);
        partida.iniciar(rodada);
        when(fachada.iniciarPartida(7L, 1L)).thenReturn(partida);

        IniciarPartidaResponse resposta = new InicioPartidaController(fachada).iniciar(7L, 1L);

        verify(fachada).iniciarPartida(7L, 1L);
        assertTrue(resposta.iniciada());
        assertEquals(7L, resposta.idPartida());
        assertEquals(1, resposta.rodada());
        assertEquals(2, resposta.jogadoresNaMesa());
    }
}
