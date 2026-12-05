package com.poker.jogador;

import com.poker.ApiTestHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Testa o POST /poker/cadastro (US01) passando pela fachada e pelas validações. */
@SpringBootTest
@AutoConfigureMockMvc
class JogadorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private String emailNovo() {
        return "jogador-" + UUID.randomUUID() + "@teste.com";
    }

    private String corpo(String nome, String email, String senha) {
        return "{\"nome\":\"" + nome + "\",\"email\":\"" + email + "\",\"senha\":\"" + senha + "\"}";
    }

    @Test
    void cadastroDevolve201ComOId() throws Exception {
        mockMvc.perform(post("/poker/cadastro").contentType(MediaType.APPLICATION_JSON)
                        .content(corpo("Ana", emailNovo(), "senhaForte1")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber());
    }

    @Test
    void emailRepetidoDevolve409() throws Exception {
        String email = emailNovo();
        mockMvc.perform(post("/poker/cadastro").contentType(MediaType.APPLICATION_JSON)
                        .content(corpo("Ana", email, "senhaForte1")))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/poker/cadastro").contentType(MediaType.APPLICATION_JSON)
                        .content(corpo("Ana", email, "senhaForte1")))
                .andExpect(status().isConflict());
    }

    @Test
    void senhaFacilDevolve400() throws Exception {
        mockMvc.perform(post("/poker/cadastro").contentType(MediaType.APPLICATION_JSON)
                        .content(corpo("Ana", emailNovo(), "123456")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", containsString("fácil")));
    }

    @Test
    void emailInvalidoDevolve400() throws Exception {
        mockMvc.perform(post("/poker/cadastro").contentType(MediaType.APPLICATION_JSON)
                        .content(corpo("Ana", "isso-nao-e-email", "senhaForte1")))
                .andExpect(status().isBadRequest());
    }
}
