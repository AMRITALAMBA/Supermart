
package com.supermart.controller;

import com.supermart.dto.ProductRequest;
import com.supermart.dto.ProductResponse;
import com.supermart.service.ProductService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @RequestBody ProductRequest request) {

        ProductResponse response =
                productService.createProduct(request);

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {

        return ResponseEntity.ok(
                productService.getAllProducts()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                productService.getProductById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @RequestBody ProductRequest request) {

        return ResponseEntity.ok(
                productService.updateProduct(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ProductResponse>> getProductsByCategory(
            @PathVariable Long categoryId) {

        return ResponseEntity.ok(
                productService.getProductsByCategory(categoryId)
        );
    }
    @PatchMapping("/{id}/quantity")
    public ProductResponse addQuantity(
            @PathVariable Long id,
            @RequestParam int quantity) {

        return productService.addQuantity(id, quantity);
    }
    @PatchMapping("/{id}/reduce")
    public ProductResponse reduceQuantity(
            @PathVariable Long id,
            @RequestParam int quantity) {

        return productService.reduceQuantity(id, quantity);
    }
    @GetMapping(params = "name")
    public ResponseEntity<ProductResponse> getProductByName(
            @RequestParam String name) {

        return ResponseEntity.ok(
                productService.getProductByName(name)
        );
    }
}