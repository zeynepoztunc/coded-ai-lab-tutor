package com.example.coded.dto;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
@Setter
public class InstructorDto {
    private String name;
    private String surname;
    private String email;
    private String password;
    private Long school_id;
    private String department;
    private Long university_id;
    //private String universityName;
}
