package com.example.bakeryproject.service;

import com.example.bakeryproject.entity.Bakery;
import com.example.bakeryproject.entity.Employee;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.repository.BakeryRepository;
import com.example.bakeryproject.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceImplTest {

    private EmployeeRepository employeeRepository;
    private BakeryRepository bakeryRepository;
    private EmployeeServiceImpl service;

    @BeforeEach
    void setup() {
        employeeRepository = mock(EmployeeRepository.class);
        bakeryRepository = mock(BakeryRepository.class);
        service = new EmployeeServiceImpl(employeeRepository, bakeryRepository);
    }

    @Test
    void create_setsBakeryAndSaves() {
        Bakery b = new Bakery("B", "A"); b.setId(10L);
        when(bakeryRepository.findById(10L)).thenReturn(Optional.of(b));

        Employee saved = new Employee("Ion", "Baker", b); saved.setId(1L);
        when(employeeRepository.save(any(Employee.class))).thenReturn(saved);

        Employee input = new Employee();
        input.setName("Ion");
        input.setRole("Baker");

        Employee result = service.create(input, 10L);

        assertThat(result.getId()).isEqualTo(1L);
        verify(employeeRepository).save(argThat(e -> e.getBakery() != null && e.getBakery().getId().equals(10L)));
    }

    @Test
    void create_whenBakeryMissing_throws() {
        when(bakeryRepository.findById(10L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.create(new Employee(), 10L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void getByBakery_filtersFromFindAll() {
        Bakery b1 = new Bakery("B1", "A1"); b1.setId(1L);
        Bakery b2 = new Bakery("B2", "A2"); b2.setId(2L);

        Employee e1 = new Employee("E1", "R", b1);
        Employee e2 = new Employee("E2", "R", b2);
        Employee e3 = new Employee("E3", "R", b1);

        when(employeeRepository.findAll()).thenReturn(List.of(e1, e2, e3));

        List<Employee> result = service.getByBakery(1L);

        assertThat(result).hasSize(2);
        assertThat(result).allMatch(e -> e.getBakery().getId().equals(1L));
    }

    @Test
    void update_updatesAndSaves() {
        Employee existing = new Employee(); existing.setId(5L); existing.setName("Old"); existing.setRole("OldRole");
        when(employeeRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(employeeRepository.save(any(Employee.class))).thenAnswer(inv -> inv.getArgument(0));

        Employee updated = new Employee(); updated.setName("New"); updated.setRole("NewRole");

        Employee result = service.update(5L, updated);

        assertThat(result.getName()).isEqualTo("New");
        assertThat(result.getRole()).isEqualTo("NewRole");
        verify(employeeRepository).save(existing);
    }

    @Test
    void delete_deletesExisting() {
        Employee existing = new Employee(); existing.setId(3L);
        when(employeeRepository.findById(3L)).thenReturn(Optional.of(existing));

        service.delete(3L);

        verify(employeeRepository).delete(existing);
    }
}
