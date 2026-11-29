package com.example.coded.dto;

import com.example.coded.model.*;
import com.example.coded.repository.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@RequiredArgsConstructor
public class UploadedLabDTO {
    private Long id;
    private boolean isPlagiarised;
    private double similarityRate;
    private String feedback;
    private String uploadKey;
    private String fileName;
    private boolean submissionStatus;
    private double grade;
    private boolean isGraded;
    // private String sourceCode;// excluded for now
    private String sourceCodeName;
    private LocalDateTime submissionDate;
    private LocalDateTime lastModified;
    private LocalDateTime gradedOn;
    private String studentFullName;
    private Long schoolId;
    //    private List<Long> uploadedLabPartIDs;
    private Long labAssignmentId;
    private Long studentId;
    private String sectionNumber;  // Assuming a student can be in multiple sections
    private UserRepository userRepository;
    private Long graded_by_id;

    //    private List<Long> uploadedLabPartIDs;
    private List<UploadedLabPartDTO> uploadedLabPartDTOS;
    private List<CodeAnalysisDTO> codeAnalysisDTOs;

    public static UploadedLabDTO fromEntity(UploadedLab uploadedLab) {
        UploadedLabDTO dto = new UploadedLabDTO();

        dto.setId(uploadedLab.getId());
        dto.setPlagiarised(uploadedLab.isPlagiarised());
        dto.setSimilarityRate(uploadedLab.getSimilarityRate());
        dto.setFeedback(uploadedLab.getFeedback());
        dto.setUploadKey(uploadedLab.getUpload_key());
        dto.setSubmissionStatus(uploadedLab.isSubmission_status());
        dto.setGrade(uploadedLab.getGrade());
        dto.setGraded(uploadedLab.is_graded());
        dto.setSourceCodeName(uploadedLab.getSource_code_name());
        dto.setSubmissionDate(uploadedLab.getSubmission_date());
        dto.setLastModified(uploadedLab.getLast_modified());
        dto.setGradedOn(uploadedLab.getGraded_on());
        dto.setStudentFullName(uploadedLab.getStudent().getFullName());
        dto.setSchoolId(uploadedLab.getStudent().getSchool_id());
        dto.setLabAssignmentId(uploadedLab.getLabAssignment().getId());
        dto.setStudentId(uploadedLab.getStudent().getId());
        //dto.setCodeAnalysisDTOs(uploadedLab.getCodeAnalysis());
//        dto.setUploadedLabPartIDs(uploadedLab.getUploadedLabPartIDs());
        dto.setUploadedLabPartDTOS(uploadedLab.getUploadedLabParts());
//        dto.setGraded_by_id(uploadedLab.getGraded_by().getId());
        if (uploadedLab.getGraded_by() != null) {
            dto.setGraded_by_id(uploadedLab.getGraded_by().getId());
        } else {
            dto.setGraded_by_id(null); // or any other appropriate value if null is not acceptable
        }

        return dto;
    }

    private void setUploadedLabPartDTOS(List<UploadedLabPart> uploadedLabParts) {
        List<UploadedLabPartDTO> uploadedLabPartDTOS = new ArrayList<>();

        if (uploadedLabParts != null) {
            for (UploadedLabPart u : uploadedLabParts) {
                uploadedLabPartDTOS.add(UploadedLabPartDTO.fromEntity(u));
            }
        }

        this.uploadedLabPartDTOS = uploadedLabPartDTOS;
    }

    /*

    private void setCodeAnalysisDTOS(List<CodeAnalysis> codeAnalyses) {
        List<CodeAnalysisDTO> codeAnalysisDTOS = new ArrayList<>();

        if (codeAnalyses != null) {
            for (CodeAnalysis u : codeAnalyses) {
                codeAnalysisDTOS.add(codeAnalysisDTOS.fromEntity(u));
            }
        }

        this.uploadedLabPartDTOS = uploadedLabPartDTOS;
    }*/
}
