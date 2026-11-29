package com.example.coded.dto;

import com.example.coded.model.UploadedLab;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GradingDto {
    private Long id;
    private double grade;
    private String feedback;
    private Long graded_by_id;


    public static GradingDto mapToGradingDTO(UploadedLab uploadedLab) {
        GradingDto gradingDTO = new GradingDto();
        gradingDTO.setId(uploadedLab.getId());
        gradingDTO.setGrade(uploadedLab.getGrade());
        gradingDTO.setFeedback(uploadedLab.getFeedback());
        gradingDTO.setGraded_by_id(uploadedLab.getGraded_by().getId());

        // Map other relevant fields
        return gradingDTO;
    }


}

