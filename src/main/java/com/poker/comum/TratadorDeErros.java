package com.poker.comum;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Pega os erros que acontecem nos controllers e transforma numa resposta JSON simples:
 * { "status": 409, "mensagem": "A mesa está cheia." }
 */
@RestControllerAdvice
public class TratadorDeErros {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<Erro> tratarErroDoJogo(ApiException erro) {
        return resposta(erro.getStatus(), erro.getMessage());
    }

    /** Cai aqui quando o JSON enviado não passa nas validações (@NotBlank, @Email, etc.). */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Erro> tratarDadosInvalidos(MethodArgumentNotValidException erro) {
        String mensagem = erro.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return resposta(HttpStatus.BAD_REQUEST, mensagem);
    }

    private ResponseEntity<Erro> resposta(HttpStatus status, String mensagem) {
        return ResponseEntity.status(status).body(new Erro(status.value(), mensagem));
    }

    public record Erro(int status, String mensagem) {
    }
}
