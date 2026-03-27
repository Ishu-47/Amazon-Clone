package com.ishu.Amazon.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ishu.Amazon.Repository.CategoryRepository;
import com.ishu.Amazon.Repository.ProductRepository;
import com.ishu.Amazon.Repository.SellerRepository;
import com.ishu.Amazon.dto.ProductRequest;
import com.ishu.Amazon.model.Category;
import com.ishu.Amazon.model.Product;
import com.ishu.Amazon.model.Seller;

import java.util.*;


@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public String addProduct(Long sellerId, ProductRequest request){
        Seller seller = sellerRepository.findById(sellerId).orElseThrow(() -> new RuntimeException("Seller profile not found"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setImageUrl(request.getImageUrl());
        product.setSeller(seller);
        product.setCategory(category);

        productRepository.save(product);
        return "Product added successfully to " + seller.getStoreName();
    }
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }
    public List<Product> getProductsByCategory(Long categoryId){
        if(!categoryRepository.existsById(categoryId)){
            throw new RuntimeException("Category not found with ID: " + categoryId);
        }
        return productRepository.findByCategoryId(categoryId);
    }
    public List<Product> searchProducts(String query){
        return productRepository.findByNameContainingIgnoreCase(query);
    }

    public Product updateProduct(Long id, ProductRequest request){
        Product product = productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product not found"));
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        return productRepository.save(product);
    }
}
