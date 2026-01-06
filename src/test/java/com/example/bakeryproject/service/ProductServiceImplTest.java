package com.example.bakeryproject.service;

import com.example.bakeryproject.entity.Bakery;
import com.example.bakeryproject.entity.Product;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.repository.BakeryRepository;
import com.example.bakeryproject.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceImplTest {

    private ProductRepository productRepository;
    private BakeryRepository bakeryRepository;
    private ProductServiceImpl service;

    @BeforeEach
    void setup() {
        productRepository = mock(ProductRepository.class);
        bakeryRepository = mock(BakeryRepository.class);
        service = new ProductServiceImpl(productRepository, bakeryRepository);
    }

    @Test
    void create_setsBakeryAndSaves() {
        Bakery b = new Bakery("B", "A"); b.setId(10L);
        when(bakeryRepository.findById(10L)).thenReturn(Optional.of(b));

        Product saved = new Product("P", 5.0, b); saved.setId(1L);
        when(productRepository.save(any(Product.class))).thenReturn(saved);

        Product input = new Product();
        input.setName("P");
        input.setPrice(5.0);

        Product result = service.create(input, 10L);

        assertThat(result.getId()).isEqualTo(1L);
        verify(productRepository).save(argThat(p -> p.getBakery() != null && p.getBakery().getId().equals(10L)));
    }

    @Test
    void create_whenBakeryMissing_throws() {
        when(bakeryRepository.findById(10L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.create(new Product(), 10L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void getByBakery_filtersFromFindAll() {
        Bakery b1 = new Bakery("B1", "A1"); b1.setId(1L);
        Bakery b2 = new Bakery("B2", "A2"); b2.setId(2L);

        Product p1 = new Product("P1", 1.0, b1);
        Product p2 = new Product("P2", 2.0, b2);
        Product p3 = new Product("P3", 3.0, b1);

        when(productRepository.findAll()).thenReturn(List.of(p1, p2, p3));

        List<Product> result = service.getByBakery(1L);

        assertThat(result).hasSize(2);
        assertThat(result).allMatch(p -> p.getBakery().getId().equals(1L));
    }

    @Test
    void update_updatesAndSaves() {
        Product existing = new Product(); existing.setId(5L); existing.setName("Old"); existing.setPrice(1.0);
        when(productRepository.findById(5L)).thenReturn(Optional.of(existing));
        when(productRepository.save(any(Product.class))).thenAnswer(inv -> inv.getArgument(0));

        Product updated = new Product(); updated.setName("New"); updated.setPrice(9.0);

        Product result = service.update(5L, updated);

        assertThat(result.getName()).isEqualTo("New");
        assertThat(result.getPrice()).isEqualTo(9.0);
        verify(productRepository).save(existing);
    }

    @Test
    void delete_deletesExisting() {
        Product existing = new Product(); existing.setId(3L);
        when(productRepository.findById(3L)).thenReturn(Optional.of(existing));

        service.delete(3L);

        verify(productRepository).delete(existing);
    }
}
