package com.poker.fachada;

import com.poker.jogador.Jogador;
import com.poker.jogador.JogadorService;
import com.poker.partida.ParticipacaoService;
import com.poker.partida.Partida;
import com.poker.partida.PartidaService;
import com.poker.carta.Carta;
import com.poker.pontuacao.ResultadoRodada;
import com.poker.rodada.RodadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * PADRÃO FACADE (Fachada).
 *
 * É a "porta de entrada" do jogo. Os controllers conversam só com esta classe e não precisam
 * saber quais serviços existem por trás. Cada método é uma ação que o jogador pode fazer.
 */
@Component
public class PokerFacade {

    private final JogadorService jogadorService;
    private final PartidaService partidaService;
    private final ParticipacaoService participacaoService;
    private final RodadaService rodadaService;

    @Autowired
    public PokerFacade(JogadorService jogadorService, PartidaService partidaService,
                       ParticipacaoService participacaoService, RodadaService rodadaService) {
        this.jogadorService = jogadorService;
        this.partidaService = partidaService;
        this.participacaoService = participacaoService;
        this.rodadaService = rodadaService;
    }

    /** US01 – cadastro de jogadores. */
    public Jogador cadastrarJogador(String nome, String email, String senha) {
        return jogadorService.cadastrar(nome, email, senha);
    }

    /** Endpoint de apoio: criar mesa. */
    public Partida criarPartida(Long idCriador, String nome, Integer maxJogadores) {
        return partidaService.criar(idCriador, nome, maxJogadores);
    }

    /** US09 – mesas que ainda não começaram e ainda têm vaga. */
    public List<Partida> listarPartidasAbertas() {
        return partidaService.listarAbertas();
    }

    /** US10 – entrar em uma partida. */
    public Partida entrarNaPartida(Long idPartida, Long idJogador) {
        return participacaoService.entrar(idPartida, idJogador);
    }

    /** US12 (+ US13) – confere as regras, embaralha, distribui as cartas e muda o status. */
    public Partida iniciarPartida(Long idPartida, Long idJogador) {
        return participacaoService.iniciar(idPartida, idJogador);
    }

    public List<Carta> verMinhaMao(Long idPartida, Long idJogador) {
        return rodadaService.minhaMao(idPartida, idJogador);
    }

    public ResultadoRodada apurarRodada(Long idPartida, Long idJogador) {
        return rodadaService.apurar(idPartida, idJogador);
    }
}
