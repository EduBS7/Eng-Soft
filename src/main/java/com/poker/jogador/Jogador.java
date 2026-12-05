package com.poker.jogador;

/** Um jogador cadastrado. A senha fica guardada com hash, nunca o texto original. */
public record Jogador(Long id, String nome, String email, String senhaHash) {
}
