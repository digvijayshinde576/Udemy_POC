package com.product.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.product.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
//@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductEvent  {
    private String eventType;
    private Product product;
}
