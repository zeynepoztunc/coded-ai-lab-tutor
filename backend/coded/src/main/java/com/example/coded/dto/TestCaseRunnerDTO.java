package com.example.coded.dto;

import com.example.coded.model.TestCase;
import com.example.coded.model.TestCaseRunner;
import com.example.coded.model.UploadedLabPart;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
public class TestCaseRunnerDTO {
    private Long id;
    private List<Long> testCaseIds;
    private List<Long> uploadedLabPartIds;

    public static TestCaseRunnerDTO fromEntity(TestCaseRunner testCaseRunner) {
        TestCaseRunnerDTO dto = new TestCaseRunnerDTO();

        dto.setId(testCaseRunner.getId());
        dto.setTestCaseIds(testCaseRunner.getTestCases());
        dto.setUploadedLabPartIds(testCaseRunner.getUploadedLabParts());
        return dto;
    }

    private void setTestCaseIds(List<TestCase> testCases) {
        List<Long> testcaseids = new ArrayList<>();

        if (testCases != null) {
            for (TestCase tc : testCases) {
                testcaseids.add(tc.getId());
            }
        }
        this.testCaseIds = testcaseids;
    }

    private void setUploadedLabPartIds(List<UploadedLabPart> uploadedLabParts) {
        List<Long> ulabids = new ArrayList<>();

        if (uploadedLabParts != null) {
            for (UploadedLabPart ulp : uploadedLabParts) {
                ulabids.add(ulp.getId());
            }
        }
        this.uploadedLabPartIds = ulabids;
    }
}
