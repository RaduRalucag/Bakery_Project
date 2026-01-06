package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.CustomerCreateRequest;
import com.example.bakeryproject.entity.Customer;
import com.example.bakeryproject.exception.GlobalExceptionHandler;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.service.CustomerService;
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

@WebMvcTest(CustomerController.class)
@Import({GlobalExceptionHandler.class, CustomerControllerTest.TestConfig.class})
class CustomerControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;
    @Autowired CustomerService customerService;

    @TestConfiguration
    static class TestConfig {
        @Bean
        CustomerService customerService() {
            return mock(CustomerService.class);
        }
    }

    @Test
    void createCustomer_returns200_andCustomerJson() throws Exception {
        CustomerCreateRequest req = new CustomerCreateRequest("Ana", "ana@test.com");

        Customer saved = new Customer();
        saved.setId(1L);
        saved.setName("Ana");
        saved.setEmail("ana@test.com");

        // controller creează Customer din req și îl trimite în service.create(...)
        when(customerService.create(any(Customer.class))).thenReturn(saved);

        mockMvc.perform(post("/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Ana"))
                .andExpect(jsonPath("$.email").value("ana@test.com"));

        verify(customerService).create(any(Customer.class));
        verifyNoMoreInteractions(customerService);
    }

    @Test
    void getAllCustomers_returnsList() throws Exception {
        Customer c1 = new Customer();
        c1.setId(1L);
        c1.setName("A");
        c1.setEmail("a@test.com");

        Customer c2 = new Customer();
        c2.setId(2L);
        c2.setName("B");
        c2.setEmail("b@test.com");

        when(customerService.getAll()).thenReturn(List.of(c1, c2));

        mockMvc.perform(get("/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(customerService).getAll();
        verifyNoMoreInteractions(customerService);
    }

    @Test
    void getCustomerById_returnsCustomer() throws Exception {
        Customer c = new Customer();
        c.setId(7L);
        c.setName("Mara");
        c.setEmail("mara@test.com");

        when(customerService.getById(7L)).thenReturn(c);

        mockMvc.perform(get("/customers/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.name").value("Mara"))
                .andExpect(jsonPath("$.email").value("mara@test.com"));

        verify(customerService).getById(7L);
        verifyNoMoreInteractions(customerService);
    }

    @Test
    void getCustomerById_notFound_returns404() throws Exception {
        when(customerService.getById(99L))
                .thenThrow(new ResourceNotFoundException("Customer not found: 99"));

        mockMvc.perform(get("/customers/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Customer not found: 99"));

        verify(customerService).getById(99L);
        verifyNoMoreInteractions(customerService);
    }

    @Test
    void updateCustomer_returnsUpdatedCustomer() throws Exception {
        Customer req = new Customer();
        req.setName("New Name");
        req.setEmail("new@test.com");

        Customer updated = new Customer();
        updated.setId(5L);
        updated.setName("New Name");
        updated.setEmail("new@test.com");

        when(customerService.update(eq(5L), any(Customer.class))).thenReturn(updated);

        mockMvc.perform(put("/customers/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5))
                .andExpect(jsonPath("$.name").value("New Name"))
                .andExpect(jsonPath("$.email").value("new@test.com"));

        verify(customerService).update(eq(5L), any(Customer.class));
        verifyNoMoreInteractions(customerService);
    }

    @Test
    void deleteCustomer_returns200() throws Exception {
        doNothing().when(customerService).delete(10L);

        mockMvc.perform(delete("/customers/10"))
                .andExpect(status().isOk());

        verify(customerService).delete(10L);
        verifyNoMoreInteractions(customerService);
    }
}
