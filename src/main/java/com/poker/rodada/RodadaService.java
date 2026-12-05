package com.poker.rodada;

import com.poker.carta.Baralho;
import com.poker.carta.Carta;
import com.poker.comum.ApiException;
import com.poker.partida.Partida;
import com.poker.partida.PartidaService;
import com.poker.pontuacao.ApuradorDeRodada;
import com.poker.pontuacao.ResultadoRodada;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RodadaService {

    private final DistribuidorDeCartas distribuidor;
    private final PartidaService partidaService;
    private final ApuradorDeRodada apurador = new ApuradorDeRodada();

    @Autowired
    public RodadaService(DistribuidorDeCartas distribuidor, PartidaService partidaService) {
        this.distribuidor = distribuidor;
        this.partidaService = partidaService;
    }

    public Rodada distribuirCartas(int numeroRodada, List<Long> idsJogadores) {
        return distribuidor.iniciarRodada(numeroRodada, idsJogadores, new Baralho());
    }

    public List<Carta> minhaMao(Long idPartida, Long idJogador) {
        return buscarRodada(idPartida, idJogador).getMao(idJogador);
    }

    public ResultadoRodada apurar(Long idPartida, Long idJogador) {
        Partida partida = partidaService.buscarPorId(idPartida);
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
        Partida partida = partidaService.buscarPorId(idPartida);
        if (!partida.temJogador(idJogador)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Este jogador não está nesta mesa.");
        }
        if (partida.getRodadaAtual() == null) {
            throw new ApiException(HttpStatus.CONFLICT, "A partida ainda não começou.");
        }
        return partida.getRodadaAtual();
    }
}
