package com.poker.pontuacao;

import com.poker.carta.Carta;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * PADRÃO STRATEGY – o "contexto".
 *
 * Esta classe conta os pontos da rodada e diz quem ganhou. Ela não sabe as regras de cada mão:
 * só pergunta para as estratégias, da mais forte para a mais fraca, e a primeira que reconhecer
 * as cartas define o tipo da mão.
 */
public class ApuradorDeRodada {

    private final List<AvaliadorDeMao> estrategias;

    /** Usa as 10 estratégias do pôquer. */
    public ApuradorDeRodada() {
        this(List.of(new RoyalFlushAvaliador(), new StraightFlushAvaliador(), new QuadraAvaliador(),
                new FullHouseAvaliador(), new FlushAvaliador(), new SequenciaAvaliador(),
                new TrincaAvaliador(), new DoisParesAvaliador(), new ParAvaliador(),
                new CartaAltaAvaliador()));
    }

    /** Recebe as estratégias que quiser (usado nos testes). Elas são ordenadas da mais forte para a mais fraca. */
    public ApuradorDeRodada(List<AvaliadorDeMao> estrategias) {
        this.estrategias = new ArrayList<>(estrategias);
        this.estrategias.sort((a, b) -> b.categoria().getPontos() - a.categoria().getPontos());
    }

    /** Descobre o tipo de mão de 5 cartas. Devolve null se nenhuma estratégia reconhecer. */
    public MaoAvaliada avaliarCinco(List<Carta> cincoCartas) {
        for (AvaliadorDeMao estrategia : estrategias) {
            if (estrategia.reconhece(cincoCartas)) {
                CategoriaMao categoria = estrategia.categoria();
                return new MaoAvaliada(categoria, AnaliseDeCartas.ordenarPorImportancia(cincoCartas),
                        AnaliseDeCartas.desempate(categoria, cincoCartas));
            }
        }
        return null;
    }

    /** Testa todas as combinações de 5 cartas e fica com a melhor. */
    public MaoAvaliada melhorMao(List<Carta> cartas) {
        if (cartas.size() < 5) {
            throw new IllegalArgumentException("Precisa de pelo menos 5 cartas.");
        }
        MaoAvaliada melhor = null;
        for (List<Carta> cinco : AnaliseDeCartas.combinacoesDeCinco(cartas)) {
            MaoAvaliada mao = avaliarCinco(cinco);
            if (mao != null && (melhor == null || mao.compareTo(melhor) > 0)) {
                melhor = mao;
            }
        }
        if (melhor == null) {
            throw new IllegalStateException("Nenhuma estratégia reconheceu as cartas.");
        }
        return melhor;
    }

    /** Monta o placar da rodada e diz quem ganhou (mais de um vencedor = empate). */
    public ResultadoRodada apurar(Map<Long, List<Carta>> maos, List<Carta> cartasDaMesa) {
        List<ResultadoJogador> placar = new ArrayList<>();
        for (Map.Entry<Long, List<Carta>> jogador : maos.entrySet()) {
            List<Carta> todas = new ArrayList<>(jogador.getValue());
            todas.addAll(cartasDaMesa); // 2 cartas do jogador + 5 da mesa
            placar.add(new ResultadoJogador(jogador.getKey(), jogador.getValue(), melhorMao(todas)));
        }

        placar.sort((a, b) -> b.mao().compareTo(a.mao())); // melhor primeiro

        List<Long> vencedores = new ArrayList<>();
        for (ResultadoJogador linha : placar) {
            if (linha.mao().compareTo(placar.get(0).mao()) == 0) {
                vencedores.add(linha.idJogador());
            }
        }
        return new ResultadoRodada(cartasDaMesa, placar, vencedores);
    }
}
