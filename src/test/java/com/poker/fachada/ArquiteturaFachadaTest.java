package com.poker.fachada;

import com.poker.partida.InicioPartidaController;
import com.poker.partida.ParticipacaoController;
import com.poker.partida.PartidaController;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Constructor;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Confere a regra do trabalho: "o modelo é acessado via Fachada".
 * Se algum controller passar a receber um service direto, este teste falha.
 * Quando o JogadorController e o RodadaController entrarem, é só acrescentá-los na lista.
 */
class ArquiteturaFachadaTest {

    @Test
    void todosOsControllersRecebemSoAFachada() {
        List<Class<?>> controllers = List.of(PartidaController.class, ParticipacaoController.class,
                InicioPartidaController.class);

        for (Class<?> controller : controllers) {
            Constructor<?>[] construtores = controller.getConstructors();
            assertEquals(1, construtores.length, controller.getSimpleName());
            assertEquals(List.of(PokerFacade.class), List.of(construtores[0].getParameterTypes()),
                    controller.getSimpleName());
        }
    }
}
