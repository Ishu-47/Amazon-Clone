package com.ishu.Amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ishu.Amazon.Repository.ProductRepository;
import com.ishu.Amazon.dto.ProductRequest;
import com.ishu.Amazon.model.Product;
import com.ishu.Amazon.service.ProductService;

import java.util.*;
// @CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/all")
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    @GetMapping("/category/{categoryId}")
    public List<Product> getProductsByCategory(@PathVariable Long categoryId){
        return productRepository.findByCategoryId(categoryId);
    }
    @GetMapping("/search")
    public List<Product> search(@RequestParam("name") String name){
        return productService.searchProducts(name);
    }

    @PostMapping("add/{sellerId}")
    public String addProduct(@PathVariable Long sellerId, @RequestBody ProductRequest request){
        return productService.addProduct(sellerId, request);
    }
    @PutMapping("update/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody ProductRequest request){
        return productService.updateProduct(id, request);
    }
}
