package com.product.controller;

import com.product.entity.Product;
import com.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/product_query")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public List<Product> getAll() {
        return productService.getAll();
    }
}




//cd C:\kafka_2.12-3.9.1
//.\bin\windows\zookeeper-server-start.bat .\config\zookeeper.properties

//cd C:\kafka_2.12-3.9.1
//.\bin\windows\kafka-server-start.bat .\config\server.properties