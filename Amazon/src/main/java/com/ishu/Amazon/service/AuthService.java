package com.ishu.Amazon.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.ishu.Amazon.Repository.UserRepository;
import com.ishu.Amazon.dto.SignupRequest;
import com.ishu.Amazon.model.User;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public String registerUser(SignupRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            return "Email is already taken!";
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("ROLE_CUSTOMER");

        userRepository.save(user);
        return "User registered successfully";
    }
}
