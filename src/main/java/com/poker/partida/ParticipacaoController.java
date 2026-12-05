package com.poker.partida;

import com.poker.fachada.PokerFacade;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/poker")
public class ParticipacaoController {

    private final PokerFacade fachada;

    public ParticipacaoController(PokerFacade fachada) {
        this.fachada = fachada;
    }

    /** US10 – Entrada em uma partida. */
    @PostMapping("/{idPartida}/entrar")
    public EntrarPartidaResponse entrar(@PathVariable("idPartida") Long idPartida,
                                        @RequestParam("idJogador") Long idJogador) {
        Partida partida = fachada.entrarNaPartida(idPartida, idJogador);
        return new EntrarPartidaResponse(true, "Jogador entrou na partida.", partida.getId(), idJogador,
                partida.getQuantidadeJogadores(), partida.getMaxJogadores());
    }
}