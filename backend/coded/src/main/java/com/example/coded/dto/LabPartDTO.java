package com.example.coded.dto;

import com.example.coded.model.LabPart;
import com.example.coded.model.TestCase;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
public class LabPartDTO {
    private Long id;
    private String partNo;
    //    private Integer questionNo;
    private String exampleIO;
    private Long labAssignmentID;
    private List<Long> testCaseIDs;
    private String question;
//    private List<TestCaseDTO> testCaseDTOS;

    public static LabPartDTO fromEntity(LabPart labPart) {
        LabPartDTO dto = new LabPartDTO();

        dto.setId(labPart.getId());
        dto.setPartNo(labPart.getPartNo());
//        dto.setQuestionNo(labPart.getQuestionNo());
        dto.setExampleIO(labPart.getExampleIO());
        dto.setLabAssignmentID(labPart.getLabAssignment().getId());
        dto.setTestCaseIDs(labPart.getTestCaseIDs());
        dto.setQuestion( labPart.getQuestion());
//        dto.setTestCaseDTOS(labPart.getTestCases());

        return dto;
    }

//    public void setTestCaseDTOS(List<TestCase> testCases) {
//        List<TestCaseDTO> testCaseDTOS = new ArrayList<>();
//
//        if (!testCases.isEmpty()) {
//            for (TestCase tc : testCases) {
//                testCaseDTOS.add(TestCaseDTO.fromEntity(tc));
//            }
//        }
//        this.testCaseDTOS = testCaseDTOS;
//    }


}
