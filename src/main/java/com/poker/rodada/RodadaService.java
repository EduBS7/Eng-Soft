package com.poker.rodada;

import com.poker.carta.Carta;
import com.poker.comum.ApiException;
import com.poker.partida.Partida;
import com.poker.partida.PartidaService;
import com.poker.pontuacao.ApuradorDeRodada;
import com.poker.pontuacao.ResultadoRodada;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

/** Consulta das cartas do jogador (US13) e apuração da rodada (Strategy). */
@Service
public class RodadaService {

    private final PartidaService partidaService;
    private final ApuradorDeRodada apurador = new ApuradorDeRodada();

    public RodadaService(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    public List<Carta> minhaMao(Long idPartida, Long idJogador) {
        return buscarRodada(idPartida, idJogador).getMao(idJogador);
    }

    /** Conta os pontos e diz quem ganhou. Se já foi apurada, devolve o mesmo resultado. */
    public ResultadoRodada apurar(Long idPartida, Long idJogador) {
        Partida partida = partidaService.buscar(idPartida);
        synchronized (partida) {
            Rodada rodada = buscarRodada(idPartida, idJogador);
            if (rodada.getResultado() == null) {
                rodada.setResultado(apurador.apurar(rodada.getMaos(), rodada.getCartasDaMesa()));
                partida.finalizar();
            }
            return rodada.getResultado();
        }
    }

    private Rodada buscarRodada(Long idPartida, Long idJogador) {
        Partida partida = partidaService.buscar(idPartida);
        if (!partida.temJogador(idJogador)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Este jogador não está nesta mesa.");
        }
        if (partida.getRodada() == null) {
            throw new ApiException(HttpStatus.CONFLICT, "A partida ainda não começou.");
        }
        return partida.getRodada();
    }
}
