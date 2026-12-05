package com.poker.comum;

import org.springframework.http.HttpStatus;

/**
 * Erro que a gente lança quando alguma regra do jogo não é cumprida.
 * Ele já carrega o código HTTP que vai voltar para quem chamou a API (400, 403, 404, 409...).
 */
public class ApiException extends RuntimeException {

    private final HttpStatus status;

    public ApiException(HttpStatus status, String mensagem) {
        super(mensagem);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
