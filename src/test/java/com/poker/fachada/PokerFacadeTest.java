package com.poker.fachada;

import com.poker.jogador.Jogador;
import com.poker.jogador.JogadorService;
import com.poker.partida.ParticipacaoService;
import com.poker.partida.Partida;
import com.poker.partida.PartidaService;
import com.poker.rodada.RodadaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** A fachada só repassa cada ação para o serviço certo. Os serviços são testados nos testes deles. */
class PokerFacadeTest {

    private JogadorService jogadorService;
    private PartidaService partidaService;
    private ParticipacaoService participacaoService;
    private RodadaService rodadaService;
    private PokerFacade fachada;

    @BeforeEach
    void preparar() {
        jogadorService = mock(JogadorService.class);
        partidaService = mock(PartidaService.class);
        participacaoService = mock(ParticipacaoService.class);
        rodadaService = mock(RodadaService.class);
        fachada = new PokerFacade(jogadorService, partidaService, participacaoService, rodadaService);
    }

    @Test
    void criarPartidaUsaOPartidaService() {
        Partida mesa = new Partida(1L, "Mesa", 1L, 4);
        when(partidaService.criar(1L, "Mesa", 4)).thenReturn(mesa);

        assertSame(mesa, fachada.criarPartida(1L, "Mesa", 4));
        verify(partidaService).criar(1L, "Mesa", 4);
    }

    @Test
    void listarPartidasAbertasUsaOPartidaService() {
        List<Partida> abertas = List.of(new Partida(1L, "Mesa", 1L, 4));
        when(partidaService.listarAbertas()).thenReturn(abertas);

        assertSame(abertas, fachada.listarPartidasAbertas());
    }

    @Test
    void entrarNaPartidaUsaOParticipacaoService() {
        Partida mesa = new Partida(1L, "Mesa", 1L, 4);
        when(participacaoService.entrar(1L, 2L)).thenReturn(mesa);

        assertSame(mesa, fachada.entrarNaPartida(1L, 2L));
        verify(participacaoService).entrar(1L, 2L);
    }

    @Test
    void iniciarPartidaUsaOParticipacaoService() {
        Partida mesa = new Partida(1L, "Mesa", 1L, 4);
        when(participacaoService.iniciar(1L, 1L)).thenReturn(mesa);

        assertSame(mesa, fachada.iniciarPartida(1L, 1L));
        verify(participacaoService).iniciar(1L, 1L);
    }

    @Test
    void cadastrarJogadorUsaOJogadorService() {
        Jogador ana = new Jogador(1L, "Ana", "ana@email.com", "hash");
        when(jogadorService.cadastrar("Ana", "ana@email.com", "senhaForte1")).thenReturn(ana);

        assertSame(ana, fachada.cadastrarJogador("Ana", "ana@email.com", "senhaForte1"));
        verify(jogadorService).cadastrar("Ana", "ana@email.com", "senhaForte1");
    }
}
