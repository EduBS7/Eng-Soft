package com.poker.jogador;

import com.poker.fachada.PokerFacade;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/poker")
public class JogadorController {

    private final PokerFacade fachada;

    public JogadorController(PokerFacade fachada) {
        this.fachada = fachada;
    }

    /** US01 – cadastra o jogador e devolve { "id": 1 }. */
    @PostMapping("/cadastro")
    @ResponseStatus(HttpStatus.CREATED)
    public JogadorCriado cadastrar(@Valid @RequestBody CadastroJogadorRequest dados) {
        Jogador jogador = fachada.cadastrarJogador(dados.nome(), dados.email(), dados.senha());
        return new JogadorCriado(jogador.id());
    }

    public record JogadorCriado(Long id) {
    }
}
