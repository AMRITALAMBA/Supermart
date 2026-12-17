
package com.supermart.service.impl;

import com.supermart.dto.ProductRequest;
import com.supermart.dto.ProductResponse;
import com.supermart.entity.Category;
import com.supermart.entity.Product;
import com.supermart.exception.ResourceNotFoundException;
import com.supermart.repository.CategoryRepository;
import com.supermart.repository.ProductRepository;
import com.supermart.service.ProductService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(
            ProductRepository productRepository,
            CategoryRepository categoryRepository) {

        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: " + request.getCategoryId()));

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(category);

        Product saved = productRepository.save(product);

        return mapToResponse(saved);
    }

    @Override
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + id));

        return mapToResponse(product);
    }


    @Override
    public ProductResponse updateProduct(Long id, ProductRequest request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + id));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Category not found with id: " + request.getCategoryId()));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(category);

        Product updated = productRepository.save(product);

        return mapToResponse(updated);
    }
    @Override
    public ProductResponse addQuantity(
            Long id, int quantity) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        product.setQuantity(product.getQuantity() + quantity);

        Product updated = productRepository.save(product);

        return mapToResponse(updated);
    }

    @Override
    public ProductResponse reduceQuantity(Long id, int quantity) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        if (quantity <= 0) {
            throw new RuntimeException(
                    "Quantity must be greater than zero");
        }

        if (product.getQuantity() < quantity) {
            throw new RuntimeException(
                    "Insufficient stock available");
        }

        product.setQuantity(product.getQuantity() - quantity);

        Product updated = productRepository.save(product);

        return mapToResponse(updated);
    }
    @Override
    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + id));

        productRepository.delete(product);
    }

    @Override
    public List<ProductResponse> getProductsByCategory(Long categoryId) {

        if (!categoryRepository.existsById(categoryId)) {
            throw new ResourceNotFoundException(
                    "Category not found with id: " + categoryId);
        }

        return productRepository.findByCategoryId(categoryId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public ProductResponse getProductByName(String name) {

        Product product = productRepository.findByName(name)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with name: " + name));

        return mapToResponse(product);
    }

    private ProductResponse mapToResponse(Product product) {
        String status;

        if (product.getQuantity() == 0) {
            status = "OUT OF STOCK";
        } else if (product.getQuantity() <= 5) {
            status = "LOW STOCK";
        } else {
            status = "IN STOCK";
        }

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory().getId(),
                product.getCategory().getName(),
                status
        );
    }
}