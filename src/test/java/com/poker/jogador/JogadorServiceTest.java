package com.poker.jogador;

import com.poker.comum.ApiException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JogadorServiceTest {

    private JogadorService service;

    @BeforeEach
    void criarService() {
        service = new JogadorService(new JogadorRepository());
    }

    @Test
    void cadastraJogadoresComIdsEmSequencia() {
        assertEquals(1L, service.cadastrar("Ana", "ana@email.com", "senhaForte1").id());
        assertEquals(2L, service.cadastrar("Bruno", "bruno@email.com", "senhaForte1").id());
    }

    @Test
    void guardaASenhaComHash() {
        Jogador jogador = service.cadastrar("Ana", "ana@email.com", "senhaForte1");

        assertNotEquals("senhaForte1", jogador.senhaHash());
        assertTrue(new BCryptPasswordEncoder().matches("senhaForte1", jogador.senhaHash()));
    }

    @Test
    void tiraEspacosEDeixaEmailEmMinusculas() {
        Jogador jogador = service.cadastrar("  Ana  ", " ANA@Email.com ", "senhaForte1");

        assertEquals("Ana", jogador.nome());
        assertEquals("ana@email.com", jogador.email());
    }

    @Test
    void naoDeixaRepetirEmailMesmoComMaiusculas() {
        service.cadastrar("Ana", "ana@email.com", "senhaForte1");

        ApiException erro = assertThrows(ApiException.class,
                () -> service.cadastrar("Ana 2", "ANA@email.com", "senhaForte1"));
        assertEquals(409, erro.getStatus().value());
    }

    @Test
    void usaACorrenteDeValidacao() {
        ApiException erro = assertThrows(ApiException.class,
                () -> service.cadastrar("Ana", "ana@email.com", "123456"));
        assertEquals(400, erro.getStatus().value());
    }

    @Test
    void buscarJogadorQueNaoExisteDa404() {
        ApiException erro = assertThrows(ApiException.class, () -> service.buscar(99L));
        assertEquals(404, erro.getStatus().value());
    }
}
