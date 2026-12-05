# Poker API

Trabalho da disciplina de Engenharia de Software: uma API de pôquer (Texas Hold'em) feita em **Java 17 com Spring Boot 3.5**.
Por enquanto os dados ficam só na memória, então quando a aplicação reinicia tudo some.

## Equipe

| Aluno | O que fez na primeira entrega | História e padrão na entrega de padrões |
|-------|-------------------------------|-----------------------------------------|
| **Eduardo** | Criação do projeto e cadastro de jogadores | US01 – Cadastro de jogadores, com **Chain of Responsibility** |
| **Willian** | Criar mesa e listar mesas abertas (US09) | US10 – Entrar em uma partida, com **Observer** |
| **João** | Cartas, baralho e distribuição (US13) | US12 – Iniciar a partida, com **Facade** |
| **Carlos** | Entrar na partida e iniciar a partida (US10 e US12) | Apuração da rodada, com **Strategy** — concluída |

## Como rodar

Precisa ter o JDK 17 e o Maven instalados.

```bash
mvn spring-boot:run   # sobe a API em http://localhost:8080
mvn test              # roda os testes
```

## Endpoints

| História | Endpoint | O que faz |
|----------|----------|-----------|
| US01 | `POST /poker/cadastro` | Cadastra o jogador (`nome`, `email`, `senha`) e devolve o `id` |
| — | `POST /poker/partidas` | Cria uma mesa (`idJogador`, `nome`, `maxJogadores`). A gente criou esse endpoint porque sem ele não dava pra testar as outras histórias |
| US09 | `GET /poker/partidasAbertas` | Lista as mesas que ainda não começaram e têm lugar |
| US10 | `POST /poker/{idPartida}/entrar?idJogador=` | Coloca o jogador na mesa |
| US12 + US13 | `POST /poker/{idPartida}/iniciar?idJogador=` | Quem criou a mesa começa o jogo, e as cartas são distribuídas (2 para cada jogador) |
| US13 | `GET /poker/{idPartida}/minhaMao?idJogador=` | Mostra as 2 cartas do jogador |
| US13 | `POST /poker/{idPartida}/apurar?idJogador=` | Apura a melhor mão e informa os vencedores |

### Exemplo de uma partida

```bash
# cadastrar dois jogadores
curl -X POST localhost:8080/poker/cadastro -H "Content-Type: application/json" \
  -d '{"nome":"Ana","email":"ana@email.com","senha":"senha123"}'          # → {"id":1}
curl -X POST localhost:8080/poker/cadastro -H "Content-Type: application/json" \
  -d '{"nome":"Bruno","email":"bruno@email.com","senha":"senha123"}'      # → {"id":2}

# Ana cria a mesa, Bruno entra e Ana começa o jogo
curl -X POST localhost:8080/poker/partidas -H "Content-Type: application/json" \
  -d '{"idJogador":1,"nome":"Mesa da Ana","maxJogadores":4}'              # → {"id":1}
curl localhost:8080/poker/partidasAbertas                                 # → [{"id":1,"nome":"Mesa da Ana","jogadoresPresentes":1,"maxJogadores":4}]
curl -X POST "localhost:8080/poker/1/entrar?idJogador=2"
curl -X POST "localhost:8080/poker/1/iniciar?idJogador=1"
```

### Erros

Quando alguma regra não é cumprida, a API devolve `{"status": ..., "mensagem": "..."}`:

| Situação | Código |
|----------|--------|
| Dados inválidos ou senha fácil demais | 400 |
| Quem pediu para iniciar não é o criador da mesa | 403 |
| Partida ou jogador não existe | 404 |
| Mesa cheia, partida já começou, e-mail repetido ou poucos jogadores | 409 |

## Padrões de projeto

### Facade – João (US12)

**Onde está:** `fachada/PokerFacade.java`

A fachada é a "porta de entrada" do jogo. Todos os controllers recebem só a `PokerFacade` e nenhum service.

**Por que usamos:** o trabalho pede que o modelo seja acessado pela fachada. Iniciar a partida é o melhor exemplo: precisa conferir se a mesa existe, se quem pediu é o criador, se tem jogadores suficientes, embaralhar, distribuir as cartas e mudar o status. Com a fachada, o controller só sabe **o que** quer fazer (`iniciarPartida`) e não **como** é feito. Se algum service mudar por dentro, os controllers continuam iguais.

**Testes:** `PokerFacadeTest`, `InicioPartidaControllerTest` e `ArquiteturaFachadaTest` (esse falha se algum controller receber um service direto).

### Chain of Responsibility – Eduardo (US01)

**Onde está:** `jogador/validacao/`

O cadastro passa por uma "corrente" de validadores. Cada um confere uma regra e, se estiver tudo certo, passa para o próximo:

```
ValidadorSenhaComum ──► ValidadorSenhaIgualAosDados ──► ValidadorEmailRepetido ──► salva o jogador
```

**Por que usamos:** o cadastro tem várias regras diferentes. Sem o padrão, o `JogadorService` ia virar um monte de `if` um embaixo do outro. Assim cada regra fica numa classe pequena, dá pra testar uma de cada vez, e para criar uma regra nova é só fazer outra classe e encaixar na corrente.

**Testes:** `ValidadoresCadastroTest` e `JogadorServiceTest`.

### Observer – Willian (US10)

**Onde está:** `partida/evento/`

Quando um jogador entra na mesa, o `ParticipacaoService` avisa os observadores pelo `NotificadorDePartida`. Os avisos são `JOGADOR_ENTROU` e `MESA_LOTADA`.

```
ParticipacaoService.entrar() ──► NotificadorDePartida ──┬─► LogDePartidaObserver        (escreve no console)
                                                        └─► HistoricoDePartidaObserver  (guarda os eventos de cada mesa)
```

**Por que usamos:** quando alguém entra na mesa, várias partes do sistema podem querer saber disso (o log, o histórico e, no futuro, avisar os outros jogadores). O código de entrar na mesa não precisa conhecer cada uma delas. Para criar um observador novo é só fazer uma classe com `@Component` que implementa `PartidaObserver`, sem mexer na US10.

**Testes:** `NotificadorDePartidaTest`, `HistoricoDePartidaObserverTest`, `EventoPartidaTest` e `ParticipacaoServiceObserverTest`.

### Strategy – Carlos

**Onde está:** `pontuacao/`

A apuração usa uma estratégia separada para cada tipo de mão. `ApuradorDeRodada` testa as mãos da mais forte para a mais fraca e informa o placar e os vencedores.

## Pastas

```
src/main/java/com/poker
├── fachada/    PokerFacade (Facade)
├── comum/      erros da API
├── jogador/    cadastro (US01) + validacao/ (Chain of Responsibility)
├── partida/    mesas, entrar e iniciar (US09, US10, US12) + evento/ (Observer)
├── carta/      Carta, Naipe, Valor e Baralho
└── rodada/     Rodada e distribuição das cartas (US13)
```
