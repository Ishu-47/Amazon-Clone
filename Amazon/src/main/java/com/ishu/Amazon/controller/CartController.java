package com.ishu.Amazon.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ishu.Amazon.dto.CartRequest;
import com.ishu.Amazon.dto.CartResponse;
import com.ishu.Amazon.security.UserDetailsImpl;
import com.ishu.Amazon.service.CartService;

// @CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
@RequestMapping("/api/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping
    public CartResponse getCart(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        return cartService.getUserCart(userDetails.getId());
    }

    @PostMapping("/add")
    public String add(@AuthenticationPrincipal UserDetailsImpl userDetails, @RequestBody CartRequest request) {
        return cartService.addToCart(userDetails.getId(), request.getProductId(), request.getQuantity());
    }

    @DeleteMapping("/remove/{productId}")
    public String remove(@AuthenticationPrincipal UserDetailsImpl userDetails, @PathVariable Long productId) {
        return cartService.removeFromCart(userDetails.getId(), productId);
    }

    @PutMapping("/decrease/{productId}")
    public String decrease(@AuthenticationPrincipal UserDetailsImpl userDetails, @PathVariable Long productId) {
        return cartService.decreaseQuantity(userDetails.getId(), productId);
    }

    @PutMapping("/update")
    public String updateQuantity(@AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody CartRequest request) {
        return cartService.updateQuantity(userDetails.getId(), request.getProductId(), request.getQuantity());
    }
}
