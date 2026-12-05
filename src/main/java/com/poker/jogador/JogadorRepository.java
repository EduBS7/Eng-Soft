package com.poker.jogador;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

/**
 * Guarda os jogadores na memória (num Map). Quando a aplicação reinicia, os dados somem.
 * Mais pra frente dá pra trocar por um banco de dados sem mexer no resto.
 */
@Repository
public class JogadorRepository {

    private final Map<Long, Jogador> jogadores = new HashMap<>();
    private long ultimoId = 0;

    public synchronized Jogador salvar(String nome, String email, String senhaHash) {
        ultimoId++;
        Jogador jogador = new Jogador(ultimoId, nome, email, senhaHash);
        jogadores.put(ultimoId, jogador);
        return jogador;
    }

    /** Devolve o jogador ou null se não existir. */
    public synchronized Jogador buscar(Long id) {
        return jogadores.get(id);
    }

    public synchronized boolean emailJaExiste(String email) {
        for (Jogador jogador : jogadores.values()) {
            if (jogador.email().equals(email)) {
                return true;
            }
        }
        return false;
    }
}
