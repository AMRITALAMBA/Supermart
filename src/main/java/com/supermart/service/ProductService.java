package com.supermart.service;



import com.supermart.dto.ProductRequest;
import com.supermart.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long id);

    ProductResponse updateProduct(Long id, ProductRequest request);

    ProductResponse addQuantity(Long id, int quantity);

    ProductResponse reduceQuantity(Long id, int quantity);

    void deleteProduct(Long id);

    List<ProductResponse> getProductsByCategory(Long categoryId);

    ProductResponse getProductByName(String name);

}
