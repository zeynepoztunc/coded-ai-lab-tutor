package com.example.coded.dto;

import com.example.coded.model.UploadedLabPart;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@RequiredArgsConstructor
public class UploadedLabPartDTO {
    private Long id;
    private String passedTests;
    private Integer passedNo;
    private Integer failedNo;
    private String sourceCodeName;
//    private String testCaseResult;
    private Map<Long, String> testCaseResults;
    //    private Long testCaseId;
//    private Long testCaseRunnerId;
    private String fileKey;
    private Long uploadedLabID;
    private Long labPartId;

    public static UploadedLabPartDTO fromEntity(UploadedLabPart uploadedLabPart) {
        UploadedLabPartDTO dto = new UploadedLabPartDTO();

        dto.setId(uploadedLabPart.getId());
        dto.setPassedTests(uploadedLabPart.getPassedTests());
        dto.setPassedNo(uploadedLabPart.getPassedNo());
        dto.setFailedNo(uploadedLabPart.getFailedNo());
        dto.setFileKey(uploadedLabPart.getFileKey());
        dto.setSourceCodeName(uploadedLabPart.getSourceCodeName());
//        dto.setTestCaseResult(uploadedLabPart.getTestCaseResult());
        dto.setTestCaseResults(uploadedLabPart.getTestCaseResults());
        dto.setUploadedLabID(uploadedLabPart.getUploadedLab().getId());
        dto.setLabPartId(uploadedLabPart.getLabPart().getId());
        return dto;
    }
}
