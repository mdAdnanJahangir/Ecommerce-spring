package com.example.FakeCommerce.schema;

import jakarta.persistence.*;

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

    @ManyToOne(fetch = FetchType.LAZY)// many products can have one category
    @JoinColumn(name="category_id",nullable = false)
    private Category category;

    private String  image ;

   private String rating;

}
