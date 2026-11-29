package com.example.FakeCommerce.schema;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "products")
public class Product extends BaseEntity{

    @Column(nullable = false)
    private String title ;

    @Column(columnDefinition = "Text")
    private String description;

    @Column(nullable = false)
    private BigDecimal price ;

    private String  image ;

    private String category;

   private String rating;

}
