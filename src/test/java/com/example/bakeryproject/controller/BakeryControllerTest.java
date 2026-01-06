package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.BakeryCreateRequest;
import com.example.bakeryproject.entity.Bakery;
import com.example.bakeryproject.exception.GlobalExceptionHandler;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.service.BakeryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BakeryController.class)
@Import({ GlobalExceptionHandler.class, BakeryControllerTest.TestConfig.class })
class BakeryControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    BakeryService bakeryService;

    @TestConfiguration
    static class TestConfig {
        @Bean
        BakeryService bakeryService() {
            return mock(BakeryService.class);
        }
    }

    @Test
    void createBakery_returns200_andBakeryJson() throws Exception {
        BakeryCreateRequest req = new BakeryCreateRequest("Sweet Spot", "123 Main Street");

        Bakery saved = new Bakery();
        saved.setId(1L);
        saved.setName("Sweet Spot");
        saved.setAddress("123 Main Street");

        when(bakeryService.create(any(BakeryCreateRequest.class))).thenReturn(saved);

        mockMvc.perform(post("/bakeries")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sweet Spot"))
                .andExpect(jsonPath("$.address").value("123 Main Street"));

        verify(bakeryService).create(any(BakeryCreateRequest.class));
        verifyNoMoreInteractions(bakeryService);
    }

    @Test
    void createBakery_invalidBody_returns400() throws Exception {
        BakeryCreateRequest req = new BakeryCreateRequest("", "");

        mockMvc.perform(post("/bakeries")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());

        verify(bakeryService, never()).create(any());
    }

    @Test
    void getAllBakeries_returnsList() throws Exception {
        Bakery b1 = new Bakery();
        b1.setId(1L);
        b1.setName("A");
        b1.setAddress("Addr 1");

        Bakery b2 = new Bakery();
        b2.setId(2L);
        b2.setName("B");
        b2.setAddress("Addr 2");

        when(bakeryService.getAll()).thenReturn(List.of(b1, b2));

        mockMvc.perform(get("/bakeries"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(bakeryService).getAll();
        verifyNoMoreInteractions(bakeryService);
    }

    @Test
    void getBakeryById_notFound_returns404() throws Exception {
        when(bakeryService.getById(99L))
                .thenThrow(new ResourceNotFoundException("Bakery not found: 99"));

        mockMvc.perform(get("/bakeries/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Bakery not found: 99"));

        verify(bakeryService).getById(99L);
        verifyNoMoreInteractions(bakeryService);
    }
}
