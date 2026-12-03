package com.example.FakeCommerce.services;

import com.example.FakeCommerce.dtos.GetProductResponseDto;
import com.example.FakeCommerce.dtos.GetProductWithDetailsResponseDto;
import com.example.FakeCommerce.schema.Category;
import com.example.FakeCommerce.schema.Product;


import com.example.FakeCommerce.dtos.CreateProductRequestDto;
import org.springframework.stereotype.Service;

import com.example.FakeCommerce.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;


import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductService{

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public List<GetProductResponseDto> getAllProducts(){
        List<Product> products = productRepository.findAll();

        List<GetProductResponseDto> responseDtos = new ArrayList<>();

        for (Product product : products){
           GetProductResponseDto responseDto = GetProductResponseDto.builder()
                    .id(product.getId())
                    .title(product.getTitle())
                    .description(product.getDescription())
                    .price(product.getPrice())
                    .image(product.getImage())
                    .rating(product.getRating())
                    .build();
           responseDtos.add(responseDto);

        }
        return responseDtos;

    }

    public GetProductWithDetailsResponseDto getProductWithDetailsById(Long id ){
         Product product = productRepository.findProductWithDetailsById(id).get(0);

                 return GetProductWithDetailsResponseDto.builder()
                         .id(product.getId())
                         .title(product.getTitle())
                         .description(product.getDescription())
                         .price(product.getPrice())
                         .category(product.getCategory().getName())
                         .image(product.getImage())
                         .rating(product.getRating())
                         .build();
    }

    public GetProductResponseDto getProductById(Long id){
        return productRepository.findById(id)
                .map(product -> GetProductResponseDto.builder()
                        .id(product.getId())
                        .title(product.getTitle())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .image(product.getImage())
                        .rating(product.getRating())
                        .build())
                .orElseThrow(()->new RuntimeException("product not found"));

    }



    public Product createProduct(CreateProductRequestDto requestDto){

        Category category = categoryService.getCategoryById(requestDto.getCategoryId());

        Product newProduct = Product.builder()
                .title(requestDto.getTitle())
                .description(requestDto.getDescription())
                .image(requestDto.getImage())
                .price(requestDto.getPrice())
                .category(category)
                .rating(requestDto.getRating())
                .build();
        return productRepository.save(newProduct);
    }

    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }

    public List<Product> getProductsdByCategory(String category){
        return productRepository.findByCategory(category);
    }

    public List<String> getAllCategories(){
        return productRepository.findAllCategories();
    }









}
