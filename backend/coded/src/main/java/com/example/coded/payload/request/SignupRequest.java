package com.example.coded.payload.request;


import java.util.Set;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class SignupRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String surname;
    @NotBlank
    private String email;
    @NotBlank
    private String password;
    @NotNull
    private Long school_id;
    @NotNull
    private Long department; //strden longa çevrildi
    @NotNull
    private Long university_id;
    //private String universityName;
}
