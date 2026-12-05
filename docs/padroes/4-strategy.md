# Strategy – US13 Distribuição de cartas e apuração da rodada

**Integrante 4**

## O que é

É quando a gente tem várias formas de fazer a mesma coisa, e cada forma vira uma classe separada que segue a mesma interface. Quem usa só chama a interface, sem saber qual classe está por trás.

## Onde usamos

Para contar os pontos da rodada e saber quem ganhou. Cada tipo de mão do pôquer virou uma estratégia:

| Pontos | Estratégia | O que reconhece |
|------:|-----------|-----------------|
| 10 | `RoyalFlushAvaliador` | 10, J, Q, K e A do mesmo naipe |
| 9 | `StraightFlushAvaliador` | 5 cartas seguidas do mesmo naipe |
| 8 | `QuadraAvaliador` | 4 cartas iguais |
| 7 | `FullHouseAvaliador` | trinca + par |
| 6 | `FlushAvaliador` | 5 cartas do mesmo naipe |
| 5 | `SequenciaAvaliador` | 5 cartas seguidas (o Ás pode ser alto ou baixo) |
| 4 | `TrincaAvaliador` | 3 cartas iguais |
| 3 | `DoisParesAvaliador` | dois pares |
| 2 | `ParAvaliador` | 2 cartas iguais |
| 1 | `CartaAltaAvaliador` | quando não forma nada |

- `AvaliadorDeMao`: a interface. Toda estratégia tem `categoria()` e `reconhece(cartas)`.
- `ApuradorDeRodada`: o "contexto". Ele junta as 2 cartas do jogador com as 5 da mesa, testa todas as combinações de 5 cartas e pergunta para as estratégias, da mais forte para a mais fraca. A primeira que reconhecer define a mão.
- Se dois jogadores tiverem o mesmo tipo de mão, ganha quem tiver as cartas mais altas (por exemplo, par de reis com Ás ganha de par de reis com Dama). Se ficar tudo igual, dá empate.

## Por que escolhemos esse padrão

- O item 2 do trabalho pede para contar os pontos e dizer quem ganhou usando Strategy.
- Cada mão tem uma regra diferente. Colocar tudo num `if/else` gigante dentro do apurador ia ficar difícil de ler e de testar.
- Cada estratégia é testada sozinha, que é o "testar cada uma das possibilidades de jogo" do enunciado.
- O apurador não conhece nenhuma regra de mão, só pergunta para as estratégias. Se um dia quiser outra variante de pôquer, é só criar ou trocar as estratégias.

## Testes

- `AvaliadoresDeMaoTest`: cada estratégia com uma mão que ela reconhece e uma que não reconhece.
- `ApuradorDeRodadaTest`: vencedor, empate, desempate pelo kicker, sequência com Ás baixo perdendo para sequência até 6, full house ganhando de flush, e um teste que prova que o apurador só usa as estratégias que recebe.
- `AnaliseDeCartasTest` e `MaoAvaliadaTest`: as funções de ajuda e a comparação entre mãos.
- `BaralhoTest` e `DistribuidorDeCartasTest`: a parte da US13 (52 cartas sem repetir, 2 por jogador, uma de cada vez).
