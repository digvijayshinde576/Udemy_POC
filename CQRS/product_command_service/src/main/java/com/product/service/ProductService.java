package com.product.service;

import com.product.dto.ProductEvent;
import com.product.entity.Product;

public interface ProductService {
    Product createProduct(ProductEvent productEvent);
    Product updateProduct(Long id,ProductEvent productEvent);

}
