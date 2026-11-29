package com.example.coded.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UniversityDTO {
    private Long id;
    private String name;
    private List<String> departmentNames;

    public UniversityDTO(Long id, String name, List<String> departmentNames) {
        this.id = id;
        this.name = name;
        this.departmentNames = departmentNames;
    }

}
