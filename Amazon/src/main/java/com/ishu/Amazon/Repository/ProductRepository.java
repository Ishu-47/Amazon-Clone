package com.ishu.Amazon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ishu.Amazon.model.Product;
import java.util.*;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findBySellerId(Long sellerId);
    List<Product> findByCategoryId(Long categoryId); 
    List<Product> findByNameContainingIgnoreCase(String name);
}
