package com.poker.rodada;

import com.poker.CartasDeTeste;
import com.poker.comum.ApiException;
import com.poker.jogador.JogadorRepository;
import com.poker.jogador.JogadorService;
import com.poker.partida.Partida;
import com.poker.partida.PartidaRepository;
import com.poker.partida.PartidaService;
import com.poker.partida.StatusPartida;
import com.poker.partida.ParticipacaoService;
import com.poker.partida.evento.NotificadorDePartida;
import com.poker.pontuacao.ResultadoRodada;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RodadaServiceTest {

    private RodadaService service;
    private Partida mesa;
    private Long ana;
    private Long bruno;
    private Long carla;

    @BeforeEach
    void preparar() {
        JogadorService jogadores = new JogadorService(new JogadorRepository());
        PartidaService partidas =
                new PartidaService(new PartidaRepository(), jogadores);
        service = new RodadaService(new DistribuidorDeCartas(), partidas);

        ana = jogadores.cadastrar("Ana", "ana@email.com", "senhaForte1").id();
        bruno = jogadores.cadastrar("Bruno", "bruno@email.com", "senhaForte1").id();
        carla = jogadores.cadastrar("Carla", "carla@email.com", "senhaForte1").id();
        mesa = partidas.criar(ana, "Mesa", 4);
        NotificadorDePartida notificador = new NotificadorDePartida(List.of());
        ParticipacaoService participacao =
                new ParticipacaoService(partidas, jogadores, service, notificador);
        participacao.entrar(mesa.getId(), bruno);
    }

    /** Começa a partida com cartas escolhidas: Ana tem par de ases, Bruno não forma nada. */
    private void comecarComCartasConhecidas() {
        Map<Long, List<com.poker.carta.Carta>> maos = new LinkedHashMap<>();
        maos.put(ana, CartasDeTeste.de("Ae Ac"));
        maos.put(bruno, CartasDeTeste.de("3p 8o"));
        mesa.iniciar(new Rodada(maos, CartasDeTeste.de("Kc 9e 6p 4c 2o")));
    }

    @Test
    void jogadorVeAsPropriasCartas() {
        comecarComCartasConhecidas();
        assertEquals(CartasDeTeste.de("3p 8o"), service.minhaMao(mesa.getId(), bruno));
    }

    @Test
    void quemNaoEstaNaMesaNaoVeCartas() {
        comecarComCartasConhecidas();
        ApiException erro = assertThrows(ApiException.class, () -> service.minhaMao(mesa.getId(), carla));
        assertEquals(403, erro.getStatus().value());
    }

    @Test
    void antesDeComecarNaoTemCartas() {
        ApiException erro = assertThrows(ApiException.class, () -> service.minhaMao(mesa.getId(), ana));
        assertEquals(409, erro.getStatus().value());
    }

    @Test
    void apurarDizQuemGanhouEFinalizaAPartida() {
        comecarComCartasConhecidas();

        ResultadoRodada resultado = service.apurar(mesa.getId(), bruno);

        assertEquals(List.of(ana), resultado.vencedores());
        assertEquals(StatusPartida.FINALIZADA, mesa.getStatus());
    }

    @Test
    void apurarDuasVezesDaOMesmoResultado() {
        comecarComCartasConhecidas();

        ResultadoRodada primeira = service.apurar(mesa.getId(), ana);
        ResultadoRodada segunda = service.apurar(mesa.getId(), bruno);

        assertSame(primeira, segunda);
    }
}
