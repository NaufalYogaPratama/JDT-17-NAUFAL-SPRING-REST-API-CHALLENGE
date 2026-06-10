package com.company.converter.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "APP_NAME=Currency Conversion Service")
@AutoConfigureMockMvc
@ActiveProfiles("dev")
public class ConverterControllerEnvTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetInfoWithEnv() throws Exception {
        mockMvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.applicationName").value("Currency Conversion Service"));
    }
}
