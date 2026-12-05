package com.poker.partida;

import com.poker.comum.ApiException;
import com.poker.jogador.JogadorRepository;
import com.poker.jogador.JogadorService;
import com.poker.partida.evento.EventoPartida;
import com.poker.partida.evento.NotificadorDePartida;
import com.poker.rodada.DistribuidorDeCartas;
import com.poker.rodada.RodadaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Testa se a US10 avisa os observadores na hora certa (padrão Observer). */
class ParticipacaoServiceObserverTest {

    private final List<EventoPartida> eventos = new ArrayList<>();
    private PartidaService partidaService;
    private ParticipacaoService participacaoService;
    private Long ana;
    private Long bruno;
    private Long carla;

    @BeforeEach
    void preparar() {
        JogadorService jogadorService = new JogadorService(new JogadorRepository());
        partidaService = new PartidaService(new PartidaRepository(), jogadorService);
        // Observador de teste: só guarda os eventos numa lista
        NotificadorDePartida notificador = new NotificadorDePartida(List.of(eventos::add));
        participacaoService = new ParticipacaoService(partidaService, jogadorService,
                new RodadaService(new DistribuidorDeCartas(), partidaService), notificador);

        ana = jogadorService.cadastrar("Ana", "ana@email.com", "senha123").id();
        bruno = jogadorService.cadastrar("Bruno", "bruno@email.com", "senha123").id();
        carla = jogadorService.cadastrar("Carla", "carla@email.com", "senha123").id();
    }

    @Test
    void avisaQuandoUmJogadorEntra() {
        Partida mesa = partidaService.criar(ana, "Mesa", 4);

        participacaoService.entrar(mesa.getId(), bruno);

        assertEquals(List.of(new EventoPartida(EventoPartida.JOGADOR_ENTROU, mesa.getId(), bruno, 2, 4)), eventos);
    }

    @Test
    void avisaQuandoAMesaLota() {
        Partida mesa = partidaService.criar(ana, "Mesa", 3);

        participacaoService.entrar(mesa.getId(), bruno);
        participacaoService.entrar(mesa.getId(), carla);

        assertEquals(3, eventos.size());
        assertEquals(EventoPartida.JOGADOR_ENTROU, eventos.get(1).tipo());
        assertEquals(EventoPartida.MESA_LOTADA, eventos.get(2).tipo());
        assertEquals(carla, eventos.get(2).idJogador());
    }

    @Test
    void naoAvisaNadaQuandoAEntradaDaErro() {
        Partida mesa = partidaService.criar(ana, "Mesa", 2);
        participacaoService.entrar(mesa.getId(), bruno);
        eventos.clear();

        assertThrows(ApiException.class, () -> participacaoService.entrar(mesa.getId(), carla)); // mesa cheia
        assertThrows(ApiException.class, () -> participacaoService.entrar(mesa.getId(), bruno)); // já está na mesa

        assertEquals(0, eventos.size());
    }

    @Test
    void naoAvisaQuandoAPartidaJaComecou() {
        Partida mesa = partidaService.criar(ana, "Mesa", 4);
        participacaoService.entrar(mesa.getId(), bruno);
        participacaoService.iniciar(mesa.getId(), ana);
        eventos.clear();

        assertThrows(ApiException.class, () -> participacaoService.entrar(mesa.getId(), carla));

        assertEquals(0, eventos.size());
    }
}
