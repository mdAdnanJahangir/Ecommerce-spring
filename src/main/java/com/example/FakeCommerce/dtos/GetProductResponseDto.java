package com.example.FakeCommerce.dtos;

import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;


@SuperBuilder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetProductResponseDto {

    private Long id ;

    private String title ;

    private String description;

    private BigDecimal price ;

    private String  image ;

    private String rating;


}
