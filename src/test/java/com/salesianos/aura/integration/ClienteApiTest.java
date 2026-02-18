package com.salesianos.aura.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ClienteApiTest {

    @Autowired private MockMvc mockMvc;

    @Test
    void testGetAll_StatusOk() throws Exception {
        mockMvc.perform(get("/api/clientes"))
               .andExpect(status().isOk())
               .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void testCreate_StatusCreated() throws Exception {
        String json = "{\"nombre\":\"Nuevo\",\"edad\":30,\"genero\":\"Otros\"}";
        mockMvc.perform(post("/api/clientes")
               .contentType(MediaType.APPLICATION_JSON)
               .content(json))
               .andExpect(status().isCreated());
    }
}