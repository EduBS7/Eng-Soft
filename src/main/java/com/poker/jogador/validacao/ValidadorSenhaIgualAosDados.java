package com.poker.jogador.validacao;

import com.poker.comum.ApiException;
import org.springframework.http.HttpStatus;

/** Não deixa a senha ser igual ao nome ou ao e-mail. */
public class ValidadorSenhaIgualAosDados extends ValidadorCadastro {

    @Override
    protected void verificar(String nome, String email, String senha) {
        if (senha.equalsIgnoreCase(nome) || senha.equalsIgnoreCase(email)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "A senha não pode ser igual ao nome ou ao e-mail.");
        }
    }
}
