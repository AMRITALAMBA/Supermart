
package com.supermart.service;

import com.supermart.dto.CategoryRequest;
import com.supermart.dto.CategoryResponse;
import com.supermart.entity.Category;
import com.supermart.exception.ResourceNotFoundException;
import com.supermart.repository.CategoryRepository;
import com.supermart.service.impl.CategoryServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    @Test
    void testCreateCategory() {

        CategoryRequest request = new CategoryRequest();
        request.setName("Bakery");
        request.setDescription("Bread and bakery products");

        when(categoryRepository.save(any(Category.class)))
                .thenAnswer(invocation -> {
                    Category category = invocation.getArgument(0);
                    category.setId(30001L);
                    return category;
                });

        CategoryResponse response =
                categoryService.createCategory(request);

        assertEquals(30001L, response.getId());
        assertEquals("Bakery", response.getName());
        assertEquals("Bread and bakery products",
                response.getDescription());

        verify(categoryRepository, times(1))
                .save(any(Category.class));
    }

    @Test
    void testGetCategoryById() {

        Category category = new Category(
                "Bakery",
                "Bread and bakery products"
        );
        category.setId(30001L);

        when(categoryRepository.findById(30001L))
                .thenReturn(Optional.of(category));

        CategoryResponse response =
                categoryService.getCategoryById(30001L);

        assertEquals(30001L, response.getId());
        assertEquals("Bakery", response.getName());

        verify(categoryRepository).findById(30001L);
    }

    @Test
    void testGetCategoryByName() {

        Category category = new Category(
                "Bakery",
                "Bread and bakery products"
        );
        category.setId(30001L);

        when(categoryRepository.findByName("Bakery"))
                .thenReturn(Optional.of(category));

        CategoryResponse response =
                categoryService.getCategoryByName("Bakery");

        assertEquals("Bakery", response.getName());
        assertEquals(30001L, response.getId());

        verify(categoryRepository).findByName("Bakery");
    }

    @Test
    void testCategoryNotFoundById() {

        when(categoryRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> categoryService.getCategoryById(999L)
        );
    }

    @Test
    void testCategoryNotFoundByName() {

        when(categoryRepository.findByName("Unknown"))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> categoryService.getCategoryByName("Unknown")
        );
    }

    @Test
    void testUpdateCategory() {

        Category category = new Category(
                "Bakery",
                "Bread and bakery products"
        );
        category.setId(30001L);

        CategoryRequest request = new CategoryRequest();
        request.setName("Fresh Bakery");
        request.setDescription("Fresh bread and bakery products");

        when(categoryRepository.findById(30001L))
                .thenReturn(Optional.of(category));
        when(categoryRepository.save(any(Category.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CategoryResponse response =
                categoryService.updateCategory(30001L, request);

        assertEquals(30001L, response.getId());
        assertEquals("Fresh Bakery", response.getName());
        assertEquals("Fresh bread and bakery products",
                response.getDescription());

        verify(categoryRepository).findById(30001L);
        verify(categoryRepository).save(category);
    }

    @Test
    void testDeleteCategory() {

        Category category = new Category(
                "Bakery",
                "Bread and bakery products"
        );
        category.setId(30001L);

        when(categoryRepository.findById(30001L))
                .thenReturn(Optional.of(category));

        categoryService.deleteCategory(30001L);

        verify(categoryRepository, times(1))
                .delete(category);
    }
}
