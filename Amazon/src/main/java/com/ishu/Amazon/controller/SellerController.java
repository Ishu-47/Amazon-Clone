package com.ishu.Amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ishu.Amazon.dto.SellerRequest;
import com.ishu.Amazon.service.SellerService;

// @CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
@RequestMapping("/api/sellers")
public class SellerController {
    
    @Autowired
    private SellerService sellerService;

    @PostMapping("/apply/{userId}")
    public String applyAsSeller(@PathVariable Long userId, @RequestBody SellerRequest request){
        return sellerService.registerSeller(userId, request);
    }
}
