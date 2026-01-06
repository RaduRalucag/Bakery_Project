package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.ProductCreateRequest;
import com.example.bakeryproject.entity.Product;
import com.example.bakeryproject.exception.GlobalExceptionHandler;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.service.ProductService;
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

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
@Import({ GlobalExceptionHandler.class, ProductControllerTest.TestConfig.class })
class ProductControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;
    @Autowired ProductService productService;

    @TestConfiguration
    static class TestConfig {
        @Bean
        ProductService productService() {
            return mock(ProductService.class);
        }
    }

    @Test
    void createProduct_returns200_andProductJson() throws Exception {
        ProductCreateRequest req = new ProductCreateRequest("Croissant", 12.5, 1L);

        Product saved = new Product();
        saved.setId(10L);
        saved.setName("Croissant");
        saved.setPrice(12.5);

        when(productService.create(any(Product.class), eq(1L))).thenReturn(saved);

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.name").value("Croissant"))
                .andExpect(jsonPath("$.price").value(12.5));

        verify(productService).create(any(Product.class), eq(1L));
        verifyNoMoreInteractions(productService);
    }

    @Test
    void getAllProducts_returnsList() throws Exception {
        Product p1 = new Product(); p1.setId(1L); p1.setName("A"); p1.setPrice(1.0);
        Product p2 = new Product(); p2.setId(2L); p2.setName("B"); p2.setPrice(2.0);

        when(productService.getAll()).thenReturn(List.of(p1, p2));

        mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(productService).getAll();
        verifyNoMoreInteractions(productService);
    }

    @Test
    void getProductById_returnsProduct() throws Exception {
        Product p = new Product();
        p.setId(7L);
        p.setName("Eclair");
        p.setPrice(9.99);

        when(productService.getById(7L)).thenReturn(p);

        mockMvc.perform(get("/products/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.name").value("Eclair"))
                .andExpect(jsonPath("$.price").value(9.99));

        verify(productService).getById(7L);
        verifyNoMoreInteractions(productService);
    }

    @Test
    void getProductById_notFound_returns404() throws Exception {
        when(productService.getById(99L))
                .thenThrow(new ResourceNotFoundException("Product not found: 99"));

        mockMvc.perform(get("/products/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Product not found: 99"));

        verify(productService).getById(99L);
        verifyNoMoreInteractions(productService);
    }

    @Test
    void getProductsByBakery_returnsList() throws Exception {
        when(productService.getByBakery(5L)).thenReturn(List.of(new Product(), new Product()));

        mockMvc.perform(get("/products/by-bakery/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(productService).getByBakery(5L);
        verifyNoMoreInteractions(productService);
    }

    @Test
    void deleteProduct_returns200() throws Exception {
        doNothing().when(productService).delete(10L);

        mockMvc.perform(delete("/products/10"))
                .andExpect(status().isOk());

        verify(productService).delete(10L);
        verifyNoMoreInteractions(productService);
    }
}
