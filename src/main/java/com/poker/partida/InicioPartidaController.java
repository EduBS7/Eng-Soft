package com.poker.partida;

import com.poker.fachada.PokerFacade;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/poker")
public class InicioPartidaController {

    private final PokerFacade fachada;

    public InicioPartidaController(PokerFacade fachada) {
        this.fachada = fachada;
    }

    /**
     * US12 – Início de uma partida.
     * Como não há login ainda, o jogador que pede o início é informado em idJogador
     * e precisa ser o criador da mesa.
     */
    @PostMapping("/{idPartida}/iniciar")
    public IniciarPartidaResponse iniciar(@PathVariable("idPartida") Long idPartida,
                                          @RequestParam("idJogador") Long idJogador) {
        Partida partida = fachada.iniciarPartida(idPartida, idJogador);
        return new IniciarPartidaResponse(true, "Partida iniciada. Cartas distribuídas.", partida.getId(),
                partida.getRodadaAtual().getNumero(), partida.getQuantidadeJogadores());
    }
}
