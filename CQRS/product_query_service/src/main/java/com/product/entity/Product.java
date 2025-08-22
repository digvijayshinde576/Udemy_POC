package com.product.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "product_query_table",schema = "product")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Product {
   @Id
   @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "product_query_seq")
   @SequenceGenerator(name = "product_query_seq",sequenceName = "product_query_seq",allocationSize = 1)
    private Long id;
    private String name;
    private String description;
    private Double price;

}
