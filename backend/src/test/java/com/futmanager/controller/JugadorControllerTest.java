package com.futmanager.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class JugadorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deberiaListarJugadoresConStatusOk() throws Exception {
        mockMvc.perform(get("/api/jugadores"))
                .andExpect(status().isOk());
    }

    @Test
    void deberiaDevolverErrorJsonSiJugadorNoExiste() throws Exception {
        mockMvc.perform(get("/api/jugadores/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.path").value("/api/jugadores/999999"));
    }
}
