package com.example.FakeCommerce.repositories;

import com.example.FakeCommerce.schema.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    List<Product> findByCategory(String category);

    @Query(nativeQuery = true,value = "SELECT DISTINCT category FROM products")
    List<String> findAllCategories();

    @Query(nativeQuery = true,
            value = "SELECT p.*, c.name as category From products p INNER JOIN categories c on category_id = c.id where p.id=:id")
    List<Product> findProductWithDetailsById(Long id);


}
