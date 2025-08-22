package com.product.service;

import com.product.dto.ProductEvent;
import com.product.entity.Product;
import com.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @KafkaListener(topics = "product-topic-event",groupId = "product_query_group")
    public void processProductEvent(ProductEvent productEvent){

        log.info("Data Coming",productEvent);
        Product product = productEvent.getProduct();
        try {
            if (productEvent.getEventType().equals("CreateEvent")){
                product.setId(null);
                productRepository.save(product);
                log.info("Data SAVED");
            }
            if (productEvent.getEventType().equals("UpdateProduct")){
                Product existingProduct = productRepository.findById(productEvent.getProduct().getId()).get();
                existingProduct.setName(product.getName());
                existingProduct.setPrice(product.getPrice());
                existingProduct.setDescription(product.getDescription());
                productRepository.save(existingProduct);
            }

        } catch (Exception e) {
            log.info("error",e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
