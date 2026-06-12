package br.edu.ufn.aula34;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Aula34SpringbootApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void deveRetornarNome() throws Exception {
        mockMvc.perform(get("/nome"))
            .andExpect(status().isOk())
            .andExpect(content().string("Joao da Silva"));
    }

    @Test
    void deveRetornarCpf() throws Exception {
        mockMvc.perform(get("/cpf"))
            .andExpect(status().isOk())
            .andExpect(content().string("123.456.789-00"));
    }

    @Test
    void deveRetornarEndereco() throws Exception {
        mockMvc.perform(get("/endereco"))
            .andExpect(status().isOk())
            .andExpect(content().string("Joao da Silva - Rua das Flores, 123"));
    }

    @Test
    void deveSomarDoisNumeros() throws Exception {
        mockMvc.perform(get("/soma").param("a", "10").param("b", "20"))
            .andExpect(status().isOk())
            .andExpect(content().string("Resultado: 30"));
    }

}
