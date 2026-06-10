package com.company.converter.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
public class ConverterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testConvertSuccess() throws Exception {
        mockMvc.perform(get("/api/converter")
                        .param("amount", "100")
                        .param("from", "USD")
                        .param("to", "IDR")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.amount").value(100))
                .andExpect(jsonPath("$.from").value("USD"))
                .andExpect(jsonPath("$.to").value("IDR"))
                .andExpect(jsonPath("$.rate").value(16000))
                .andExpect(jsonPath("$.result").value(1600000));
    }

    @Test
    public void testConvertValidationAmountZero() throws Exception {
        mockMvc.perform(get("/api/converter")
                        .param("amount", "0")
                        .param("from", "USD")
                        .param("to", "IDR"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Amount must be greater than zero"));
    }

    @Test
    public void testConvertValidationFromEmpty() throws Exception {
        mockMvc.perform(get("/api/converter")
                        .param("amount", "100")
                        .param("from", "")
                        .param("to", "IDR"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("From currency cannot be empty"));
    }

    @Test
    public void testConvertValidationToEmpty() throws Exception {
        mockMvc.perform(get("/api/converter")
                        .param("amount", "100")
                        .param("from", "USD")
                        .param("to", ""))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("To currency cannot be empty"));
    }

    @Test
    public void testConvertUnsupportedCurrency() throws Exception {
        mockMvc.perform(get("/api/converter")
                        .param("amount", "100")
                        .param("from", "USD")
                        .param("to", "EUR"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", containsString("is not configured")));
    }

    @Test
    public void testGetInfoDefault() throws Exception {
        mockMvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.applicationName").value("Unknown Application"));
    }

    @Test
    public void testGetProfileDev() throws Exception {
        mockMvc.perform(get("/api/profile"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Running in Development"));
    }

    @Test
    public void testGetRates() throws Exception {
        mockMvc.perform(get("/api/rates"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(4)))
                .andExpect(jsonPath("$[0].from").value("USD"))
                .andExpect(jsonPath("$[0].to").value("IDR"))
                .andExpect(jsonPath("$[0].rate").value(16000));
    }
}
