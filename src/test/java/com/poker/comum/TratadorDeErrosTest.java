package com.poker.comum;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TratadorDeErrosTest {

    @Test
    void transformaErroDoJogoEmRespostaComStatusEMensagem() {
        TratadorDeErros tratador = new TratadorDeErros();

        ResponseEntity<TratadorDeErros.Erro> resposta =
                tratador.tratarErroDoJogo(new ApiException(HttpStatus.CONFLICT, "A mesa está cheia."));

        assertEquals(409, resposta.getStatusCode().value());
        assertEquals(new TratadorDeErros.Erro(409, "A mesa está cheia."), resposta.getBody());
    }
}
