package com.example.coded.dto;
import com.example.coded.model.Course;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CourseDTO {
    private Long id;
    private String courseCode;
    private String courseName;
    private String semester;
    private String coordinatorName;
    private String universityName;
    private Integer noOfSections;
    private String uploadKey;
    private Integer sectionNumber; // Section number

    public static CourseDTO fromEntity(Course course) {
        CourseDTO dto = new CourseDTO();
        dto.setId(course.getId());
        dto.setCourseCode(course.getCourseCode());
        dto.setCourseName(course.getCourseName());
        dto.setSemester(course.getSemester());
        dto.setUploadKey( course.getUploadKey());


        // Set other fields as needed
        if (course.getCoordinator() != null) {
            dto.setCoordinatorName(course.getCoordinator().getName()); // Assuming Instructor has a getName() method
        }
        if (course.getUniversity() != null) {
            dto.setUniversityName(course.getUniversity().getName()); // Assuming University has a getName() method
        }

        return dto;
    }

}


