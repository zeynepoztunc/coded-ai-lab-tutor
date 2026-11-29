package com.example.coded.dto;

import com.example.coded.model.CodeAnalysis;
import com.example.coded.model.CodeReview;
import com.example.coded.model.Student;
import com.example.coded.model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@RequiredArgsConstructor


public class CodeReviewDTO {

    private String comment;
    private long lineOfCode;
    private UserDTO commentedOn;
    private UserDTO whoCommented;
    private String codeFileKey;


    public static CodeReviewDTO fromEntity(CodeReview codeReview) {
        CodeReviewDTO dto = new CodeReviewDTO();

        dto.setComment(codeReview.getComment());
        dto.setLineOfCode(codeReview.getLineOfCode());
        dto.setCodeFileKey(codeReview.getCodeFileKey());
        dto.setWhoCommented(UserDTO.fromEntity(codeReview.getWhoCommented())); // Convert User to UserDTO
        dto.setCommentedOn(UserDTO.fromEntity(codeReview.getCommentedOn())); // Convert User to UserDTO
        return dto;
    }
}
