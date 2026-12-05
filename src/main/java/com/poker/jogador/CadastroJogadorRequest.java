package com.poker.jogador;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** O JSON que chega no POST /poker/cadastro. */
public record CadastroJogadorRequest(
        @NotBlank(message = "o nome é obrigatório")
        String nome,

        @NotBlank(message = "o e-mail é obrigatório")
        @Email(message = "o e-mail é inválido")
        String email,

        @NotBlank(message = "a senha é obrigatória")
        @Size(min = 6, max = 72, message = "a senha deve ter entre 6 e 72 caracteres")
        String senha) {
}
