# Observer – US10 Entrar em uma partida

**Integrante 2**

## O que é

É quando um objeto avisa vários outros que alguma coisa aconteceu, sem precisar saber quem eles são. Quem quer ser avisado se "inscreve" como observador.

## Onde usamos

Quando um jogador entra numa mesa (US10), no método `entrar` do `ParticipacaoService`:

```
ParticipacaoService.entrar(...) ──► NotificadorDePartida ──┬─► LogDePartidaObserver        (escreve no console)
                                      notificar(evento)    └─► HistoricoDePartidaObserver  (guarda os eventos de cada mesa)
```

- `PartidaObserver`: a interface que todo observador implementa.
- `NotificadorDePartida`: guarda a lista de observadores e avisa todos.
- `LogDePartidaObserver` e `HistoricoDePartidaObserver`: os dois observadores que fizemos.
- `EventoPartida`: o aviso em si. Tem dois tipos: `JOGADOR_ENTROU` (alguém sentou na mesa) e `MESA_LOTADA` (a mesa encheu).

Tudo fica na pasta `src/main/java/com/poker/partida/evento/`.

## Por que escolhemos esse padrão

- Quando alguém entra na mesa, várias partes do sistema podem querer saber disso: o log, o histórico e, no futuro, avisar os outros jogadores na tela. O código de entrar na mesa não deveria conhecer cada uma dessas partes.
- Para criar um observador novo é só fazer uma classe com `@Component` que implementa `PartidaObserver`. O Spring coloca ela no notificador sozinho, e o `ParticipacaoService` não muda nada.
- A única mudança na US10 foi chamar o `notificador` depois que o jogador entra. As regras de entrar (mesa cheia, partida já iniciada, jogador repetido) continuaram iguais.
- Fica fácil de testar: nos testes a gente coloca um observador de mentira que só guarda os eventos numa lista.

## Testes

- `NotificadorDePartidaTest`: confere se todos os observadores são avisados.
- `HistoricoDePartidaObserverTest`: confere se o histórico guarda os eventos separados por mesa.
- `EventoPartidaTest`: confere se o evento pega os dados certos da mesa.
- `ParticipacaoServiceObserverTest`: confere se a US10 avisa quando alguém entra e quando a mesa lota, e se não avisa nada quando a entrada dá erro.
