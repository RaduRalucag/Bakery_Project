package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.EmployeeCreateRequest;
import com.example.bakeryproject.entity.Employee;
import com.example.bakeryproject.exception.GlobalExceptionHandler;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.service.EmployeeService;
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

@WebMvcTest(EmployeeController.class)
@Import({ GlobalExceptionHandler.class, EmployeeControllerTest.TestConfig.class })
class EmployeeControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;
    @Autowired EmployeeService employeeService;

    @TestConfiguration
    static class TestConfig {
        @Bean
        EmployeeService employeeService() {
            return mock(EmployeeService.class);
        }
    }

    @Test
    void createEmployee_returns200_andEmployeeJson() throws Exception {
        // Ajustează constructorul dacă EmployeeCreateRequest are validări/alte tipuri.
        EmployeeCreateRequest req = new EmployeeCreateRequest("Radu", "Baker", 1L);

        Employee saved = new Employee();
        saved.setId(10L);
        saved.setName("Radu");
        saved.setRole("Baker");

        when(employeeService.create(any(Employee.class), eq(1L))).thenReturn(saved);

        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.name").value("Radu"))
                .andExpect(jsonPath("$.role").value("Baker"));

        verify(employeeService).create(any(Employee.class), eq(1L));
        verifyNoMoreInteractions(employeeService);
    }

//    @Test
//    void createEmployee_invalidBody_returns400() throws Exception {
//        // presupunem validation pe EmployeeCreateRequest: ex @NotBlank, @Size, @NotNull etc.
//        EmployeeCreateRequest req = new EmployeeCreateRequest("", "", null);
//
//        mockMvc.perform(post("/employees")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(req)))
//                .andExpect(status().isBadRequest());
//
//        verifyNoInteractions(employeeService);
//    }

    @Test
    void getAllEmployees_returnsList() throws Exception {
        when(employeeService.getAll()).thenReturn(List.of(new Employee(), new Employee()));

        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(employeeService).getAll();
        verifyNoMoreInteractions(employeeService);
    }

    @Test
    void getEmployeeById_returnsEmployee() throws Exception {
        Employee e = new Employee();
        e.setId(7L);
        e.setName("Ana");
        e.setRole("Cashier");

        when(employeeService.getById(7L)).thenReturn(e);

        mockMvc.perform(get("/employees/7"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.name").value("Ana"))
                .andExpect(jsonPath("$.role").value("Cashier"));

        verify(employeeService).getById(7L);
        verifyNoMoreInteractions(employeeService);
    }

    @Test
    void getEmployeeById_notFound_returns404() throws Exception {
        when(employeeService.getById(99L))
                .thenThrow(new ResourceNotFoundException("Employee not found: 99"));

        mockMvc.perform(get("/employees/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Employee not found: 99"));

        verify(employeeService).getById(99L);
        verifyNoMoreInteractions(employeeService);
    }

    @Test
    void getEmployeesByBakery_returnsList() throws Exception {
        when(employeeService.getByBakery(5L)).thenReturn(List.of(new Employee(), new Employee(), new Employee()));

        mockMvc.perform(get("/employees/by-bakery/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3));

        verify(employeeService).getByBakery(5L);
        verifyNoMoreInteractions(employeeService);
    }

    @Test
    void deleteEmployee_returns200() throws Exception {
        doNothing().when(employeeService).delete(10L);

        mockMvc.perform(delete("/employees/10"))
                .andExpect(status().isOk());

        verify(employeeService).delete(10L);
        verifyNoMoreInteractions(employeeService);
    }
}
