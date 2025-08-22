package com.product.service;

import com.product.dto.ProductEvent;
import com.product.entity.Product;
import com.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;
    private final KafkaTemplate<String,ProductEvent> kafkaTemplate;

    public Product createProduct(ProductEvent productEvent) {
        Product product = productRepository.save(productEvent.getProduct());
        ProductEvent event=new ProductEvent("CreateEvent",product);
        System.out.println(event);
        kafkaTemplate.send("product-topic-event",event);
        return product ;
    }

    public Product updateProduct(Long id, ProductEvent productEvent) {
        Product newProduct = productEvent.getProduct();
        Product existingProduct = productRepository.findById(id).get();
        existingProduct.setName(newProduct.getName());
        existingProduct.setDescription(newProduct.getDescription());
        existingProduct.setPrice(newProduct.getPrice());
        Product saved = productRepository.save(existingProduct);
        ProductEvent event=new ProductEvent("UpdateProduct",saved);
        System.out.println(event);
        kafkaTemplate.send("product-topic-event",event);
        return saved;


    }
}
