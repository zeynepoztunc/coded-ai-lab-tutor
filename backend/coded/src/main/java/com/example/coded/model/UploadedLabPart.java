package com.example.coded.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Map;

@Entity
@Table(name="uploaded_lab_part")
@Getter
@Setter
public class UploadedLabPart extends BaseModel implements Serializable {
    @Column(name = "passed_test_cases", nullable = true)
    private String passedTests; // may change the type

    @Column(name = "passed_tcase_num", nullable = true)
    private Integer passedNo;//number of passed testcases

    @Column(name = "failed_tcase_num", nullable = true)
    private Integer failedNo;//number of failed testcases

    @Column(name = "source_code", nullable = true)
    private byte[] sourceCode;

    @Column(name = "file_key", nullable = true)
    private String fileKey;

    @Column(name = "source_code_file_name", nullable = false)
    private String sourceCodeName;

//    @Column(name = "test_case_result", nullable = true)
//    private String testCaseResult; // belki boolean?
    @ElementCollection
    @CollectionTable(name = "uploaded_lab_part_test_case_results",
            joinColumns = {@JoinColumn(name = "uploaded_lab_part_id", referencedColumnName = "id")})
    @MapKeyColumn(name = "test_case_id")
    @Column(name = "test_case_results")
    private Map<Long, String> testCaseResults;

    @ManyToOne
    @JoinColumn(name = "test_case_runner_id", nullable = true)
    private TestCaseRunner testCaseRunner;

    @ManyToOne
    @JoinColumn(name = "uploaded_lab_assignment_id", nullable = true)
    private UploadedLab uploadedLab;

    // add to lab part as well
    @ManyToOne
    @JoinColumn(name = "lab_part_id", nullable = false)
    private LabPart labPart;

}
