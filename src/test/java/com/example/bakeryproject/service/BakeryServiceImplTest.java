package com.example.bakeryproject.service;

import com.example.bakeryproject.dto.BakeryCreateRequest;
import com.example.bakeryproject.entity.Bakery;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.repository.BakeryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class BakeryServiceImplTest {

    private BakeryRepository bakeryRepository;
    private BakeryServiceImpl service;

    @BeforeEach
    void setup() {
        bakeryRepository = mock(BakeryRepository.class);
        service = new BakeryServiceImpl(bakeryRepository);
    }

    @Test
    void create_mapsRequestAndSaves() {
        BakeryCreateRequest req = new BakeryCreateRequest("B1", "Addr 1");
        Bakery saved = new Bakery("B1", "Addr 1"); saved.setId(1L);

        when(bakeryRepository.save(any(Bakery.class))).thenReturn(saved);

        Bakery result = service.create(req);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("B1");
        assertThat(result.getAddress()).isEqualTo("Addr 1");
        verify(bakeryRepository).save(any(Bakery.class));
    }

    @Test
    void getAll_returnsList() {
        when(bakeryRepository.findAll()).thenReturn(List.of(new Bakery("B", "A")));

        assertThat(service.getAll()).hasSize(1);
        verify(bakeryRepository).findAll();
    }

    @Test
    void getById_found_returns() {
        Bakery b = new Bakery("B", "A"); b.setId(2L);
        when(bakeryRepository.findById(2L)).thenReturn(Optional.of(b));

        assertThat(service.getById(2L).getId()).isEqualTo(2L);
    }

    @Test
    void getById_notFound_throws() {
        when(bakeryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void update_updatesFieldsAndSaves() {
        Bakery existing = new Bakery("Old", "OldAddr"); existing.setId(5L);
        when(bakeryRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(bakeryRepository.save(any(Bakery.class))).thenAnswer(inv -> inv.getArgument(0));

        Bakery updated = new Bakery("New", "NewAddr");

        Bakery result = service.update(5L, updated);

        assertThat(result.getName()).isEqualTo("New");
        assertThat(result.getAddress()).isEqualTo("NewAddr");
        verify(bakeryRepository).save(existing);
    }

    @Test
    void delete_findsThenDeletes() {
        Bakery existing = new Bakery("B", "A"); existing.setId(3L);
        when(bakeryRepository.findById(3L)).thenReturn(Optional.of(existing));

        service.delete(3L);

        verify(bakeryRepository).delete(existing);
    }
}
