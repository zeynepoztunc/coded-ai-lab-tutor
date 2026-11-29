package com.example.coded.security.services;


import java.util.*;

import com.example.coded.model.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class UserDetailsImpl implements UserDetails {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String self;
    private String userType;
    @JsonIgnore
    private String password;

    //  might not need this if there are no rules
    private Collection<? extends GrantedAuthority> authorities;

    public UserDetailsImpl(Long id, String self, String password,
                           Collection<? extends GrantedAuthority> authorities) {
        this.id = id;
        this.self = self;
        this.password = password;
        this.authorities = authorities;
    }

    public static UserDetailsImpl build(User user) {
        List<GrantedAuthority> authorities = new ArrayList<>();

        String userType = getUserType(user);        // gives a type like "INSTRUCTOR", "STUDENT", etc.
        authorities.add(new SimpleGrantedAuthority("ROLE_" + userType.toUpperCase()));

        return new UserDetailsImpl(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                authorities); // Pass the authorities
    }

    // Helper method to determine the user type
    private static String getUserType(User user) {
        if (user instanceof Instructor) {
            return "INSTRUCTOR";
        } else if (user instanceof Student) {
            return "STUDENT";
        } else if (user instanceof TA) {
            return "TA";
        } else if (user instanceof Tutor) {
            return "TUTOR";
        }
        return "UNKNOWN";
    }


    // Getters and implementation of UserDetails methods

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return self;
    }
    public String getUserType() {
        return userType;
    }


    @Override
    public String getPassword() {
        return password;
    }

    // Use self as the username
    @Override
    public String getUsername() {
        return self;
    }


    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        UserDetailsImpl user = (UserDetailsImpl) o;
        return Objects.equals(id, user.id);
    }

}
