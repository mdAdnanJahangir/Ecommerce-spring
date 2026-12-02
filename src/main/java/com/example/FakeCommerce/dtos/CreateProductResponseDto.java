package com.example.FakeCommerce.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductResponseDto {

    private Long id ;

    private String title ;

    private String description;

    private BigDecimal price ;

    private String  image ;

    private String rating;


}
