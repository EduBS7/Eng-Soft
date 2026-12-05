# Facade (Fachada) – US12 Iniciar a partida

**Integrante 3**

## O que é

Uma classe que serve de "porta de entrada" para um sistema. Quem usa só fala com ela e não precisa saber o que tem por trás.

## Onde usamos

Na `PokerFacade`. Os controllers de partida recebem só a fachada e nenhum service:

```
PartidaController ──────────┐
ParticipacaoController ─────┼──► PokerFacade ──┬─► PartidaService
InicioPartidaController ────┘                  └─► ParticipacaoService ──► RodadaService ──► DistribuidorDeCartas
```

À medida que os controllers de jogador (cadastro) e de rodada (mão e apuração) forem integrados, eles também passam a falar só com a fachada, que ganha os métodos correspondentes.

## Por que escolhemos esse padrão

- O trabalho pede que o modelo seja acessado pela fachada.
- Iniciar a partida é o melhor exemplo: é preciso conferir se a mesa existe, se quem pediu é o criador, se há jogadores suficientes, embaralhar, distribuir as cartas e mudar o status. Sem a fachada, o controller teria que conhecer tudo isso.
- Com a fachada, o controller só sabe **o que** quer fazer (`iniciarPartida`) e não **como** é feito.
- Se algum service mudar por dentro, os controllers continuam iguais.

## Testes

- `PokerFacadeTest`: confere que cada ação da fachada é repassada ao service certo.
- `InicioPartidaControllerTest`: confere que o endpoint de iniciar chama a fachada e monta a resposta.
- `ArquiteturaFachadaTest`: confere que todos os controllers recebem só a `PokerFacade`. Se alguém colocar um service direto num controller, esse teste falha.
- Os testes de endpoint já existentes (`ParticipacaoControllerTest`, `PartidaControllerTest`) continuam valendo, porque as URLs e as respostas não mudaram.
