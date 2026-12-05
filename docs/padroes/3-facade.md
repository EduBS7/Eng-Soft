# Facade (Fachada) – US12 Iniciar a partida

**Integrante 3**

## O que é

Uma classe que serve de "porta de entrada" para um sistema. Quem usa só fala com ela e não precisa saber o que tem por trás.

## Onde usamos

Na `PokerFacade`. Os controllers recebem só a fachada e nenhum service:

```
Controllers ──► PokerFacade ──┬─► PartidaService
  (HTTP)                      ├─► ParticipacaoService ──► RodadaService ──► DistribuidorDeCartas
                              └─► (demais serviços entram conforme forem sendo integrados)
```

## Por que escolhemos esse padrão

- O trabalho pede que o modelo seja acessado pela fachada.
- Iniciar a partida é o melhor exemplo: é preciso conferir se a mesa existe, se quem pediu é o criador, se há jogadores suficientes, embaralhar, distribuir as cartas e mudar o status. Sem a fachada, o controller teria que conhecer tudo isso.
- Com a fachada, o controller só sabe **o que** quer fazer (`iniciarPartida`) e não **como** é feito.
- Se algum service mudar por dentro, os controllers continuam iguais.

## Testes

- `PokerFacadeTest`: confere que cada ação da fachada é repassada ao service certo.
