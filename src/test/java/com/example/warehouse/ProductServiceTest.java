package com.example.warehouse;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    ProductService.ProductRepository repository =
            mock(ProductService.ProductRepository.class);

    ProductService service =
            new ProductService(repository);

    // 1. thêm stock hợp lệ
    @Test
    void testAddStock() {

        ProductService.Product product =
                new ProductService.Product("P01", 10);

        when(repository.findById("P01"))
                .thenReturn(Optional.of(product));

        int result = service.updateStock("P01", 5);

        assertThat(result).isEqualTo(15);
    }

    // 2. trừ stock hợp lệ
    @Test
    void testSubtractStock() {

        ProductService.Product product =
                new ProductService.Product("P01", 10);

        when(repository.findById("P01"))
                .thenReturn(Optional.of(product));

        int result = service.updateStock("P01", -3);

        assertThat(result).isEqualTo(7);
    }

    // 3. trừ quá số lượng
    @Test
    void testNegativeStock() {

        ProductService.Product product =
                new ProductService.Product("P01", 5);

        when(repository.findById("P01"))
                .thenReturn(Optional.of(product));

        assertThatThrownBy(() ->
                service.updateStock("P01", -10))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 4. sản phẩm không tồn tại
    @Test
    void testProductNotFound() {

        when(repository.findById("P99"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                service.updateStock("P99", 5))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 5. kiểm tra save được gọi
    @Test
    void testSaveCalled() {

        ProductService.Product product =
                new ProductService.Product("P01", 10);

        when(repository.findById("P01"))
                .thenReturn(Optional.of(product));

        service.updateStock("P01", 5);

        verify(repository).save(product);
    }
}