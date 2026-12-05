package com.poker;

import com.poker.fachada.PokerFacade;
import com.poker.jogador.JogadorRepository;
import com.poker.jogador.JogadorService;
import com.poker.partida.ParticipacaoService;
import com.poker.partida.PartidaRepository;
import com.poker.partida.PartidaService;
import com.poker.partida.evento.LogDePartidaObserver;
import com.poker.partida.evento.NotificadorDePartida;
import com.poker.rodada.DistribuidorDeCartas;
import com.poker.rodada.RodadaService;

import java.util.List;

public class CenarioDeTeste {

    public final JogadorService jogadores = new JogadorService(new JogadorRepository());
    public final PartidaService partidas =
            new PartidaService(new PartidaRepository(), jogadores);
    public final DistribuidorDeCartas distribuidor = new DistribuidorDeCartas();
    public final RodadaService rodadas = new RodadaService(distribuidor, partidas);
    public final NotificadorDePartida notificador =
            new NotificadorDePartida(List.of(new LogDePartidaObserver()));
    public final ParticipacaoService participacao =
            new ParticipacaoService(partidas, jogadores, rodadas, notificador);
    public final PokerFacade fachada =
            new PokerFacade(jogadores, partidas, participacao, rodadas);

    public Long novoJogador(String nome) {
        return jogadores.cadastrar(nome, nome.toLowerCase() + "@email.com", "senhaForte1").id();
    }
}
