package com.poker.jogador;

import com.poker.comum.ApiException;
import com.poker.jogador.validacao.ValidadorCadastro;
import com.poker.jogador.validacao.ValidadorEmailRepetido;
import com.poker.jogador.validacao.ValidadorSenhaComum;
import com.poker.jogador.validacao.ValidadorSenhaIgualAosDados;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/** US01 – Cadastro de jogadores. */
@Service
public class JogadorService {

    private final JogadorRepository repositorio;
    private final BCryptPasswordEncoder criptografia = new BCryptPasswordEncoder();

    // Primeiro elo da corrente de validações (padrão Chain of Responsibility)
    private final ValidadorCadastro validacoes;

    public JogadorService(JogadorRepository repositorio) {
        this.repositorio = repositorio;

        // Montamos a corrente: senha comum -> senha igual ao nome/e-mail -> e-mail repetido
        ValidadorCadastro primeiro = new ValidadorSenhaComum();
        primeiro.setProximo(new ValidadorSenhaIgualAosDados())
                .setProximo(new ValidadorEmailRepetido(repositorio));
        this.validacoes = primeiro;
    }

    public synchronized Jogador cadastrar(String nome, String email, String senha) {
        nome = nome.trim();
        email = email.trim().toLowerCase();

        // Se alguma regra falhar, o validador lança um erro e o cadastro para aqui
        validacoes.validar(nome, email, senha);

        return repositorio.salvar(nome, email, criptografia.encode(senha));
    }

    public Jogador buscar(Long id) {
        Jogador jogador = repositorio.buscar(id);
        if (jogador == null) {
            throw new ApiException(HttpStatus.NOT_FOUND, "Jogador não encontrado: " + id);
        }
        return jogador;
    }
}
