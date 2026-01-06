package com.example.bakeryproject.service;

import com.example.bakeryproject.dto.OrderCreateRequest;
import com.example.bakeryproject.entity.*;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.repository.CustomerRepository;
import com.example.bakeryproject.repository.EmployeeRepository;
import com.example.bakeryproject.repository.OrderRepository;
import com.example.bakeryproject.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceImplTest {

    private OrderRepository orderRepository;
    private CustomerRepository customerRepository;
    private EmployeeRepository employeeRepository;
    private ProductRepository productRepository;

    private OrderServiceImpl service;

    @BeforeEach
    void setup() {
        orderRepository = mock(OrderRepository.class);
        customerRepository = mock(CustomerRepository.class);
        employeeRepository = mock(EmployeeRepository.class);
        productRepository = mock(ProductRepository.class);

        service = new OrderServiceImpl(orderRepository, customerRepository, employeeRepository, productRepository);
    }

    @Test
    void placeOrder_buildsOrderWithItemsAndSaves() {
        Customer c = new Customer("Ana", "ana@x.com"); c.setId(1L);
        Employee e = new Employee(); e.setId(2L); e.setName("Ion"); e.setRole("Baker");

        Product p1 = new Product(); p1.setId(10L); p1.setName("P1"); p1.setPrice(5.0);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));
        when(employeeRepository.findById(2L)).thenReturn(Optional.of(e));
        when(productRepository.findById(10L)).thenReturn(Optional.of(p1));

        when(orderRepository.save(any(Order.class))).thenAnswer(inv -> {
            Order o = inv.getArgument(0);
            o.setId(100L);
            return o;
        });

        OrderCreateRequest req = new OrderCreateRequest(
                1L,
                2L,
                List.of(new OrderCreateRequest.OrderItemRequest(10L, 2))
        );

        Order result = service.placeOrder(req);

        assertThat(result.getId()).isEqualTo(100L);
        assertThat(result.getCustomer().getId()).isEqualTo(1L);
        assertThat(result.getEmployee().getId()).isEqualTo(2L);
        assertThat(result.getItems()).hasSize(1);
        assertThat(result.getItems().get(0).getProduct().getId()).isEqualTo(10L);
        assertThat(result.getItems().get(0).getQuantity()).isEqualTo(2);

        verify(orderRepository).save(any(Order.class));
    }

    @Test
    void placeOrder_customerMissing_throws() {
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());

        OrderCreateRequest req = new OrderCreateRequest(1L, 2L, List.of());
        assertThatThrownBy(() -> service.placeOrder(req)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void placeOrder_employeeMissing_throws() {
        Customer c = new Customer("Ana", "ana@x.com"); c.setId(1L);
        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));
        when(employeeRepository.findById(2L)).thenReturn(Optional.empty());

        OrderCreateRequest req = new OrderCreateRequest(1L, 2L, List.of());
        assertThatThrownBy(() -> service.placeOrder(req)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void placeOrder_productMissing_throws() {
        Customer c = new Customer("Ana", "ana@x.com"); c.setId(1L);
        Employee e = new Employee(); e.setId(2L);

        when(customerRepository.findById(1L)).thenReturn(Optional.of(c));
        when(employeeRepository.findById(2L)).thenReturn(Optional.of(e));
        when(productRepository.findById(10L)).thenReturn(Optional.empty());

        OrderCreateRequest req = new OrderCreateRequest(
                1L, 2L, List.of(new OrderCreateRequest.OrderItemRequest(10L, 1))
        );

        assertThatThrownBy(() -> service.placeOrder(req)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void getById_notFound_throws() {
        when(orderRepository.findById(9L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.getById(9L)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_deletesExisting() {
        Order existing = new Order(); existing.setId(3L);
        when(orderRepository.findById(3L)).thenReturn(Optional.of(existing));

        service.delete(3L);

        verify(orderRepository).delete(existing);
    }
}
