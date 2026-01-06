package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.OrderCreateRequest;
import com.example.bakeryproject.entity.Order;
import com.example.bakeryproject.exception.GlobalExceptionHandler;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.service.OrderService;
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

@WebMvcTest(OrderController.class)
@Import({ GlobalExceptionHandler.class, OrderControllerTest.TestConfig.class })
class OrderControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;
    @Autowired OrderService orderService;

    @TestConfiguration
    static class TestConfig {
        @Bean
        OrderService orderService() {
            return mock(OrderService.class);
        }
    }

    @Test
    void placeOrder_returns200_andOrderJson() throws Exception {
        Order saved = new Order();
        saved.setId(1L);

        when(orderService.placeOrder(any(OrderCreateRequest.class))).thenReturn(saved);

        String validJson = """
        {
          "customerId": 1,
          "employeeId": 2,
          "items": [
            { "productId": 10, "quantity": 1 }
          ]
        }
        """;

        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(orderService).placeOrder(any(OrderCreateRequest.class));
        verifyNoMoreInteractions(orderService);
    }


    @Test
    void getAllOrders_returnsList() throws Exception {
        when(orderService.getAll()).thenReturn(List.of(new Order(), new Order()));

        mockMvc.perform(get("/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(orderService).getAll();
        verifyNoMoreInteractions(orderService);
    }

    @Test
    void getOrderById_returnsOrder() throws Exception {
        Order o = new Order();
        o.setId(7L);

        when(orderService.getById(7L)).thenReturn(o);

        mockMvc.perform(get("/orders/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7));

        verify(orderService).getById(7L);
        verifyNoMoreInteractions(orderService);
    }

    @Test
    void getOrderById_notFound_returns404() throws Exception {
        when(orderService.getById(99L))
                .thenThrow(new ResourceNotFoundException("Order not found: 99"));

        mockMvc.perform(get("/orders/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Order not found: 99"));

        verify(orderService).getById(99L);
        verifyNoMoreInteractions(orderService);
    }

    @Test
    void deleteOrder_returns200() throws Exception {
        doNothing().when(orderService).delete(10L);

        mockMvc.perform(delete("/orders/10"))
                .andExpect(status().isOk());

        verify(orderService).delete(10L);
        verifyNoMoreInteractions(orderService);
    }
}
