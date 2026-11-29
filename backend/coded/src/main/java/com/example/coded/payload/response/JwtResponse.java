package com.example.coded.payload.response;


import java.util.List;

public class JwtResponse {
    private String token;
    private String type = "Bearer"; //http auth
    private Long id;
    private String self;
    private String userType;


    public JwtResponse(String accessToken, Long id, String self,String userType ) {
        this.token = accessToken;
        this.id = id;
        this.self = self;
        this.userType = userType;
    }

    // Getters and setters
    public String getAccessToken() {
        return token;
    }

    public void setAccessToken(String accessToken) {
        this.token = accessToken;
    }

    public String getTokenType() {
        return type;
    }

    public void setTokenType(String tokenType) {
        this.type = tokenType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return self;
    }

    public void setEmail(String self) {
        this.self = self;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }



}
