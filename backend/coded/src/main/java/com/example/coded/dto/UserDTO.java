package com.example.coded.dto;

import com.example.coded.model.CodeReview;
import com.example.coded.model.User;
import com.example.coded.model.Course;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@RequiredArgsConstructor
public class UserDTO {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String password; // how should this be handled??
    private String department;
    private Long universityId;
    private String universityName;
    private List<String> courseNames;
    private Long school_id;

    public static UserDTO fromEntity(User user) {
        UserDTO dto = new UserDTO();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setDepartment(user.getDepartment());
        dto.setSurname(user.getSurname());
        dto.setEmail(user.getEmail());
        dto.setSchool_id(user.getSchool_id());
        dto.setUniversityId(user.getUniversity().getId());
        dto.setUniversityName(user.getUniversity().getName());
        dto.setCourseNames(user.getCourses().stream().map(Course::getCourseName).collect(Collectors.toList()));
        dto.setSchool_id(user.getSchool_id());
        return dto;
    }
}


