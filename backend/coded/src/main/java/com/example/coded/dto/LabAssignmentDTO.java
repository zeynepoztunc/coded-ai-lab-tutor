package com.example.coded.dto;

import com.example.coded.model.LabAssignment;
import com.example.coded.model.LabPart;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class LabAssignmentDTO {
    private Long id;
    private Integer labNo;
    private LocalDateTime deadline;
    private LocalDateTime publishTime;
    private String version;
    private boolean plagCheck;
    private boolean partialPoints;
    private Integer noOfParts;
    private double similarityRate;
    private boolean codeAnalyzer;
    private boolean lateSubmission;
    private double latePolicyRate;
    private boolean autoGrading;
    private boolean viewTestCaseResult;
    private String latePolicyInterval;
    private String objective;
    private List<Long> uploadedLabIDs;
    private String uploadKey;
    private String fileName;
//    private List<LabPartDTO> labPartDTOS;
    private List<Long> labPartIds;

    // Assuming LabAssignment has getters for these fields
    public static LabAssignmentDTO fromEntity(LabAssignment labAssignment) {
        LabAssignmentDTO dto = new LabAssignmentDTO();
        dto.setId(labAssignment.getId());
        dto.setLabNo(labAssignment.getLabNo());
        dto.setDeadline(labAssignment.getDeadline());
        dto.setPublishTime(labAssignment.getPublish_time());
        dto.setVersion(labAssignment.getVersion());
        dto.setUploadKey(labAssignment.getUpload_key());
        dto.setPlagCheck(labAssignment.isPlagCheck());
        dto.setPartialPoints(labAssignment.isPartialPoints());
        dto.setNoOfParts(labAssignment.getNoOfParts());
        dto.setSimilarityRate(labAssignment.getSimilarityRate());
        dto.setCodeAnalyzer(labAssignment.isCodeAnalyzer());
        dto.setLateSubmission(labAssignment.isLateSubmission());
        dto.setLatePolicyRate(labAssignment.getLatePolicyRate());
        dto.setAutoGrading(labAssignment.isAutoGrading());
        dto.setViewTestCaseResult(labAssignment.isViewTestCaseResult());
        dto.setLatePolicyInterval(labAssignment.getLatePolicyInterval());
        dto.setObjective(labAssignment.getObjective());
        dto.setFileName(labAssignment.getFile_name());
//        dto.setLabPartDTOS(labAssignment.getLabParts());
        dto.setLabPartIds(labAssignment.getLabPartIDs());

        return dto;
    }

//    public void setLabPartDTOS(List<LabPart> labParts) {
//        List<LabPartDTO> labPartDTOS = new ArrayList<>();
//
//        if (!labParts.isEmpty()) {
//            for (LabPart lp : labParts) {
//                labPartDTOS.add(LabPartDTO.fromEntity(lp));
//            }
//        }
//    }
}
