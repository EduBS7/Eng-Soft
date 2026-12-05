package com.poker.jogador.validacao;

import com.poker.comum.ApiException;
import org.springframework.http.HttpStatus;

import java.util.List;

/** Não deixa usar senhas muito fáceis, tipo 123456. */
public class ValidadorSenhaComum extends ValidadorCadastro {

    private static final List<String> SENHAS_COMUNS = List.of(
            "123456", "1234567", "12345678", "123456789", "654321",
            "111111", "000000", "password", "qwerty", "abcdef");

    @Override
    protected void verificar(String nome, String email, String senha) {
        if (SENHAS_COMUNS.contains(senha.toLowerCase())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "A senha é muito fácil. Escolha outra.");
        }
    }
}
