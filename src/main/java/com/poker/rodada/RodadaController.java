package com.poker.rodada;

import com.poker.carta.Carta;
import com.poker.fachada.PokerFacade;
import com.poker.pontuacao.ResultadoJogador;
import com.poker.pontuacao.ResultadoRodada;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/poker")
public class RodadaController {

    private final PokerFacade fachada;

    public RodadaController(PokerFacade fachada) {
        this.fachada = fachada;
    }

    /** Endpoint extra da US13: o jogador vê as 2 cartas que recebeu. */
    @GetMapping("/{idPartida}/minhaMao")
    public MinhaMao minhaMao(@PathVariable("idPartida") Long idPartida,
                             @RequestParam("idJogador") Long idJogador) {
        List<Carta> cartas = fachada.verMinhaMao(idPartida, idJogador);
        return new MinhaMao(idPartida, idJogador, textos(cartas));
    }

    /** Apura a rodada: pontos de cada jogador e quem ganhou. */
    @PostMapping("/{idPartida}/apurar")
    public Resultado apurar(@PathVariable("idPartida") Long idPartida,
                            @RequestParam("idJogador") Long idJogador) {
        ResultadoRodada resultado = fachada.apurarRodada(idPartida, idJogador);

        List<LinhaDoPlacar> placar = new ArrayList<>();
        for (ResultadoJogador linha : resultado.placar()) {
            placar.add(new LinhaDoPlacar(linha.idJogador(), linha.mao().categoria().getNome(), linha.pontos(),
                    textos(linha.cartasFechadas()), textos(linha.mao().cartas()),
                    resultado.vencedores().contains(linha.idJogador())));
        }
        return new Resultado(idPartida, resultado.empate(), resultado.vencedores(),
                textos(resultado.cartasDaMesa()), placar);
    }

    /** Transforma as cartas em texto, tipo ["A♠", "10♥"]. */
    private List<String> textos(List<Carta> cartas) {
        List<String> lista = new ArrayList<>();
        for (Carta carta : cartas) {
            lista.add(carta.toString());
        }
        return lista;
    }

    public record MinhaMao(Long idPartida, Long idJogador, List<String> cartas) {
    }

    public record LinhaDoPlacar(Long idJogador, String mao, int pontos, List<String> cartas,
                                List<String> melhorMao, boolean venceu) {
    }

    public record Resultado(Long idPartida, boolean empate, List<Long> vencedores,
                            List<String> cartasDaMesa, List<LinhaDoPlacar> placar) {
    }
}
