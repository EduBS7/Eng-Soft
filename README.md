# Poker API

Trabalho de pôquer (Texas Hold'em) feito em **Java 17 com Spring Boot 3**.
Por enquanto os dados ficam só na memória, então quando a aplicação reinicia tudo some.

## Como rodar

Precisa ter o JDK 17 (ou mais novo) e o Maven instalados.

```bash
mvn spring-boot:run   # sobe a API em http://localhost:8080
mvn test              # roda os testes
```

## Histórias que fizemos

| História | Endpoint | O que faz |
|----------|----------|-----------|
| US01 – Cadastro de jogadores | `POST /poker/cadastro` | Cadastra o jogador (`nome`, `email`, `senha`) e devolve o `id` |
| US09 – Partidas disponíveis | `GET /poker/partidasAbertas` | Mostra as mesas que ainda não começaram e têm lugar |
| US10 – Entrar em uma partida | `POST /poker/{idPartida}/entrar?idJogador=` | Coloca o jogador na mesa |
| US12 – Iniciar a partida | `POST /poker/{idPartida}/iniciar?idJogador=` | Quem criou a mesa começa o jogo |
| US13 – Distribuição de cartas | acontece sozinha quando a partida começa | Embaralha, dá 2 cartas para cada jogador e separa 5 cartas da mesa — **parte concluída** |

### Endpoints extras

A gente precisou criar alguns endpoints que não estavam nas histórias, senão não dava pra testar:

| Endpoint | Pra que serve |
|----------|---------------|
| `POST /poker/partidas` | Criar uma mesa |
| `GET /poker/{idPartida}/minhaMao?idJogador=` | Ver as 2 cartas que o jogador recebeu |
| `POST /poker/{idPartida}/apurar?idJogador=` | Contar os pontos e dizer quem ganhou |
| `GET /poker/{idPartida}/eventos` | Ver o que aconteceu na mesa (quem entrou, se lotou) |

Tem exemplos de chamadas em [`docs/EXEMPLOS-CURL.md`](docs/EXEMPLOS-CURL.md).

## Padrões de projeto

| Padrão | Onde está | História | Quem fez |
|--------|-----------|----------|----------|
| Chain of Responsibility | `jogador/validacao/` | US01 | Integrante 1 |
| Observer | `partida/evento/` | US10 | Integrante 2 |
| Facade | `fachada/PokerFacade.java` | US12 | Integrante 3 |
| Strategy | `pontuacao/` | US13 + apuração | Integrante 4 |

O resumo está em [`docs/PADROES-DE-PROJETO.md`](docs/PADROES-DE-PROJETO.md) e a justificativa de cada um está na pasta [`docs/padroes/`](docs/padroes/).
A divisão do trabalho está em [`docs/DIVISAO-EQUIPE.md`](docs/DIVISAO-EQUIPE.md).

## Regras que a gente decidiu

- **Erros:** 400 quando os dados estão errados, 403 quando a pessoa não tem permissão, 404 quando não encontra, 409 quando tem conflito (mesa cheia, partida já começou, e-mail repetido, poucos jogadores).
- **Mesa:** de 2 a 10 lugares (se não falar nada, fica com 6). Quem cria já senta na mesa. Precisa de pelo menos 2 jogadores pra começar.
- **Quem inicia:** como ainda não tem login, o `idJogador` vai na URL e tem que ser o criador da mesa.
- **Cartas:** cada jogador recebe 2 cartas, uma de cada vez, e a mesa recebe 5.
- **Apuração:** ainda não tem apostas, então a rodada é apurada direto com as 5 cartas da mesa. Os pontos vão de 1 (carta alta) até 10 (royal flush). Se dois jogadores tiverem o mesmo tipo de mão, ganha quem tiver as cartas mais altas.
- **Senha:** tem que ter de 6 a 72 caracteres, não pode ser muito fácil nem igual ao nome ou ao e-mail. Ela é guardada com hash (BCrypt).

## O que ainda falta

- Login: hoje quem souber o `idJogador` consegue agir como aquele jogador.
- Apostas e as etapas flop, turn e river.
- Banco de dados (hoje é tudo na memória).
- Mais de uma rodada por partida.

## Pastas

```
src/main/java/com/poker
├── fachada/    PokerFacade (a porta de entrada do jogo)
├── comum/      erros da API
├── jogador/    US01 (+ validacao/: Chain of Responsibility)
├── partida/    US09, US10, US12 (+ evento/: Observer)
├── carta/      Carta, Baralho
├── rodada/     distribuição das cartas (US13), ver a mão e apurar
└── pontuacao/  Strategy: uma classe para cada tipo de mão
```
