package com.example.coded.service;
import com.example.coded.model.User;
import com.example.coded.exception.NotFoundException;
import com.example.coded.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import com.example.coded.model.User;
import com.example.coded.repository.UserRepository;
//import com.example.coded.security.JwtTokenProvider;

import com.example.coded.model.User;
import com.example.coded.exception.NotFoundException;
import com.example.coded.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationService {

    @Autowired
    private UserRepository userRepository;

    public String authenticate(String self, String password) {
        User user = userRepository.findByEmail(self)
                .orElseThrow(() -> new NotFoundException("User not found"));

        // Check if the user's password is null or empty
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new NotFoundException("User's password is not set");
        }

        // Now, you can safely compare passwords
        if (!user.getPassword().equals(password)) {
            throw new NotFoundException("Invalid credentials");
        }

        return "Authentication successful!";
    }


}


