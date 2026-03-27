package com.ishu.Amazon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ishu.Amazon.Repository.SellerRepository;
import com.ishu.Amazon.Repository.UserRepository;
import com.ishu.Amazon.dto.SellerRequest;
import com.ishu.Amazon.model.Seller;
import com.ishu.Amazon.model.User;

import jakarta.transaction.Transactional;

@Service
public class SellerService {
    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public String registerSeller(Long userId, SellerRequest request){
        User user = userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));

        if("ROLE_SELLER".equals(user.getRole())){
            return "User is already a seller!";
        }

        Seller seller = new Seller();
        seller.setStoreName(request.getStoreName());
        seller.setDescription(request.getDescription());
        seller.setUser(user);
        seller.setVerified(false);

        user.setRole("ROLE_SELLER");

        sellerRepository.save(seller);
        userRepository.save(user);
        return "Congratulation! You are now a seller.";
    }
}
