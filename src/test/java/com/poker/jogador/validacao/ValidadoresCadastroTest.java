package com.poker.jogador.validacao;

import com.poker.comum.ApiException;
import com.poker.jogador.JogadorRepository;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidadoresCadastroTest {

    @Test
    void senhaComumEhRecusada() {
        ApiException erro = assertThrows(ApiException.class,
                () -> new ValidadorSenhaComum().validar("Ana", "ana@email.com", "123456"));
        assertEquals(400, erro.getStatus().value());
    }

    @Test
    void senhaComumIgnoraMaiusculas() {
        assertThrows(ApiException.class,
                () -> new ValidadorSenhaComum().validar("Ana", "ana@email.com", "QWERTY"));
    }

    @Test
    void senhaDiferenteDasComunsPassa() {
        new ValidadorSenhaComum().validar("Ana", "ana@email.com", "cavalo-azul");
    }

    @Test
    void senhaIgualAoNomeEhRecusada() {
        assertThrows(ApiException.class,
                () -> new ValidadorSenhaIgualAosDados().validar("Mariana", "mari@email.com", "mariana"));
    }

    @Test
    void senhaIgualAoEmailEhRecusada() {
        assertThrows(ApiException.class,
                () -> new ValidadorSenhaIgualAosDados().validar("Ana", "ana@email.com", "ana@email.com"));
    }

    @Test
    void emailRepetidoEhRecusadoComConflito() {
        JogadorRepository repositorio = new JogadorRepository();
        repositorio.salvar("Ana", "ana@email.com", "hash");

        ApiException erro = assertThrows(ApiException.class,
                () -> new ValidadorEmailRepetido(repositorio).validar("Outra", "ana@email.com", "senhaForte1"));
        assertEquals(409, erro.getStatus().value());
    }

    @Test
    void emailNovoPassa() {
        new ValidadorEmailRepetido(new JogadorRepository()).validar("Ana", "ana@email.com", "senhaForte1");
    }

    @Test
    void correnteChamaOsElosNaOrdem() {
        List<String> chamados = new ArrayList<>();
        ValidadorCadastro primeiro = new ValidadorQueAnota("A", chamados);
        primeiro.setProximo(new ValidadorQueAnota("B", chamados))
                .setProximo(new ValidadorQueAnota("C", chamados));

        primeiro.validar("Ana", "ana@email.com", "senhaForte1");

        assertEquals(List.of("A", "B", "C"), chamados);
    }

    @Test
    void correnteParaNoPrimeiroEloQueRecusa() {
        List<String> chamados = new ArrayList<>();
        ValidadorCadastro primeiro = new ValidadorSenhaComum();
        primeiro.setProximo(new ValidadorQueAnota("depois", chamados));

        assertThrows(ApiException.class, () -> primeiro.validar("Ana", "ana@email.com", "123456"));
        assertEquals(List.of(), chamados); // o próximo elo nem foi chamado
    }

    /** Elo de mentira que só anota que foi chamado. */
    private static class ValidadorQueAnota extends ValidadorCadastro {
        private final String nome;
        private final List<String> chamados;

        ValidadorQueAnota(String nome, List<String> chamados) {
            this.nome = nome;
            this.chamados = chamados;
        }

        @Override
        protected void verificar(String nomeJogador, String email, String senha) {
            chamados.add(nome);
        }
    }
}
