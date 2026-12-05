package com.poker.jogador.validacao;

/**
 * PADRÃO CHAIN OF RESPONSIBILITY (Cadeia de Responsabilidade).
 *
 * Cada validador é um "elo" da corrente. Ele confere uma regra e, se estiver tudo certo,
 * passa para o próximo elo. Se a regra falhar, ele lança um erro e a corrente para.
 */
public abstract class ValidadorCadastro {

    private ValidadorCadastro proximo;

    /** Liga o próximo elo e devolve ele, pra poder escrever a.setProximo(b).setProximo(c). */
    public ValidadorCadastro setProximo(ValidadorCadastro proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public void validar(String nome, String email, String senha) {
        verificar(nome, email, senha);
        if (proximo != null) {
            proximo.validar(nome, email, senha);
        }
    }

    /** A regra de cada elo. Se não passar, lança ApiException. */
    protected abstract void verificar(String nome, String email, String senha);
}
