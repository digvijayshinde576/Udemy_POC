package com.product.controller;

import com.product.dto.ProductEvent;
import com.product.entity.Product;
import com.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product_command")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public Product createProduct(@RequestBody ProductEvent productEvent) {
        return productService.createProduct(productEvent);
    }

    @PatchMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody ProductEvent productEvent) {
        return productService.updateProduct(id,productEvent);

    }
}
