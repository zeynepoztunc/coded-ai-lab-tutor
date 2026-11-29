package com.example.coded.dto;

import com.example.coded.model.LabPart;
import com.example.coded.model.TestCase;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class TestCaseDTO {
    private Long id;
    private String type;
    private String input;
    private String output;
    private String answerKey;
//    private LabPartDTO labPart;
    private Long testCaseRunnerId;
//    private byte[]????????? file; or file name ????

    public static TestCaseDTO fromEntity(TestCase testCase) {
        TestCaseDTO dto = new TestCaseDTO();

        dto.setId(testCase.getId());
        dto.setType(testCase.getType());
        dto.setInput(testCase.getInput());
        dto.setOutput(testCase.getOutput());
        dto.setAnswerKey(testCase.getAnswerKey());
//        dto.setLabPart(LabPartDTO.fromEntity(testCase.getLabPart()));
        if (testCase.getTestCaseRunner() != null) {
            dto.setTestCaseRunnerId( testCase.getTestCaseRunner().getId());
        } else {
            dto.setTestCaseRunnerId(null); // or any other appropriate value if null is not acceptable
        }
//        dto.setTestCaseRunnerId( testCase.getTestCaseRunner().getId());
        //dto.setTestCaseRunner(TestCaseRunnerDTO.fromEntity(testCase.getTestCaseRunner()));

        return dto;
    }
}
