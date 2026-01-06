package com.example.bakeryproject.service;

import com.example.bakeryproject.entity.Customer;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerServiceImplTest {

    private CustomerRepository customerRepository;
    private CustomerServiceImpl service;

    @BeforeEach
    void setup() {
        customerRepository = mock(CustomerRepository.class);
        service = new CustomerServiceImpl(customerRepository);
    }

    @Test
    void create_saves() {
        Customer saved = new Customer("Ana", "ana@x.com"); saved.setId(1L);
        when(customerRepository.save(any(Customer.class))).thenReturn(saved);

        Customer result = service.create(new Customer("Ana", "ana@x.com"));

        assertThat(result.getId()).isEqualTo(1L);
        verify(customerRepository).save(any(Customer.class));
    }

    @Test
    void getAll_returnsList() {
        when(customerRepository.findAll()).thenReturn(List.of(new Customer("A", "a@x.com")));
        assertThat(service.getAll()).hasSize(1);
    }

    @Test
    void getById_found() {
        Customer c = new Customer("A", "a@x.com"); c.setId(2L);
        when(customerRepository.findById(2L)).thenReturn(Optional.of(c));

        assertThat(service.getById(2L).getId()).isEqualTo(2L);
    }

    @Test
    void getById_notFound_throws() {
        when(customerRepository.findById(9L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.getById(9L)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void update_setsFieldsAndSaves() {
        Customer existing = new Customer("Old", "old@x.com"); existing.setId(5L);
        when(customerRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(customerRepository.save(any(Customer.class))).thenAnswer(inv -> inv.getArgument(0));

        Customer updated = new Customer("New", "new@x.com");
        Customer result = service.update(5L, updated);

        assertThat(result.getName()).isEqualTo("New");
        assertThat(result.getEmail()).isEqualTo("new@x.com");
        verify(customerRepository).save(existing);
    }

    @Test
    void delete_deletesExisting() {
        Customer existing = new Customer("A", "a@x.com"); existing.setId(3L);
        when(customerRepository.findById(3L)).thenReturn(Optional.of(existing));

        service.delete(3L);

        verify(customerRepository).delete(existing);
    }
}
