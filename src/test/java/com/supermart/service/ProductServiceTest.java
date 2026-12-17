
package com.supermart.service;

import com.supermart.dto.ProductRequest;
import com.supermart.dto.ProductResponse;
import com.supermart.entity.Category;
import com.supermart.entity.Product;
import com.supermart.exception.ResourceNotFoundException;
import com.supermart.repository.CategoryRepository;
import com.supermart.repository.ProductRepository;
import com.supermart.service.impl.ProductServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Category category;
    private Product product;
    private ProductRequest request;

    @BeforeEach
    void setUp() {

        category = new Category("Fruits", "Fresh fruits");
        category.setId(30001L);

        product = new Product();
        product.setId(1L);
        product.setName("Apple");
        product.setDescription("Fresh red apples");
        product.setPrice(new BigDecimal("120.00"));
        product.setQuantity(50);
        product.setCategory(category);

        request = new ProductRequest();
        request.setName("Apple");
        request.setDescription("Fresh red apples");
        request.setPrice(new BigDecimal("120.00"));
        request.setQuantity(50);
        request.setCategoryId(30001L);
    }

    @Test
    void testCreateProduct() {

        when(categoryRepository.findById(30001L))
                .thenReturn(Optional.of(category));

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> {
                    Product p = invocation.getArgument(0);
                    p.setId(1L);
                    return p;
                });

        ProductResponse response =
                productService.createProduct(request);

        assertEquals(1L, response.getId());
        assertEquals("Apple", response.getName());
        assertEquals(30001L, response.getCategoryId());
        assertEquals("Fruits", response.getCategoryName());

        verify(productRepository).save(any(Product.class));
    }

    @Test
    void testGetAllProducts() {

        when(productRepository.findAll())
                .thenReturn(List.of(product));

        List<ProductResponse> response =
                productService.getAllProducts();

        assertEquals(1, response.size());
        assertEquals("Apple", response.get(0).getName());
    }

    @Test
    void testGetProductById() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        ProductResponse response =
                productService.getProductById(1L);

        assertEquals(1L, response.getId());
        assertEquals("Apple", response.getName());
    }

    @Test
    void testUpdateProduct() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(categoryRepository.findById(30001L))
                .thenReturn(Optional.of(category));

        request.setName("Green Apple");
        request.setPrice(new BigDecimal("150.00"));

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProductResponse response =
                productService.updateProduct(1L, request);

        assertEquals("Green Apple", response.getName());
        assertEquals(new BigDecimal("150.00"), response.getPrice());
    }

    @Test
    void testDeleteProduct() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        productService.deleteProduct(1L);

        verify(productRepository).delete(product);
    }

    @Test
    void testGetProductsByCategory() {

        when(categoryRepository.existsById(30001L))
                .thenReturn(true);

        when(productRepository.findByCategoryId(30001L))
                .thenReturn(List.of(product));

        List<ProductResponse> response =
                productService.getProductsByCategory(30001L);

        assertEquals(1, response.size());
        assertEquals("Apple", response.get(0).getName());
    }

    @Test
    void testProductNotFound() {

        when(productRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> productService.getProductById(999L)
        );
    }

    @Test
    void testCategoryNotFoundWhileCreatingProduct() {

        when(categoryRepository.findById(999L))
                .thenReturn(Optional.empty());

        request.setCategoryId(999L);

        assertThrows(
                ResourceNotFoundException.class,
                () -> productService.createProduct(request)
        );
    }

    @Test
    void testCategoryNotFoundWhileSearchingProducts() {

        when(categoryRepository.existsById(999L))
                .thenReturn(false);

        assertThrows(
                ResourceNotFoundException.class,
                () -> productService.getProductsByCategory(999L)
        );
    }
}
