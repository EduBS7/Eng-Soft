package com.poker.jogador.validacao;

import com.poker.comum.ApiException;
import com.poker.jogador.JogadorRepository;
import org.springframework.http.HttpStatus;

/** Não deixa cadastrar dois jogadores com o mesmo e-mail. */
public class ValidadorEmailRepetido extends ValidadorCadastro {

    private final JogadorRepository repositorio;

    public ValidadorEmailRepetido(JogadorRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    protected void verificar(String nome, String email, String senha) {
        if (repositorio.emailJaExiste(email)) {
            throw new ApiException(HttpStatus.CONFLICT, "Já existe um jogador com este e-mail.");
        }
    }
}
