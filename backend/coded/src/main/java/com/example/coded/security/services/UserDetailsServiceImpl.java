package com.example.coded.security.services;

import com.example.coded.model.User;
import com.example.coded.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.Optional;

    @Service
    public class UserDetailsServiceImpl implements UserDetailsService {

        @Autowired
        private UserRepository userRepository;

        @Override
        public UserDetails loadUserByUsername(String self) throws UsernameNotFoundException {
            User user = userRepository.findByEmail(self)
                    .orElseThrow(() -> new UsernameNotFoundException("User Not Found with self: " + self));

            // Assuming UserDetailsImpl has a constructor or a static build method that takes a User entity
            // and transforms it into UserDetailsImpl
            return UserDetailsImpl.build(user);
        }

    }
