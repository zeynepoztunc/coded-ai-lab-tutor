package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="lab_part")
@RequiredArgsConstructor
@Getter
@Setter
public class LabPart extends BaseModel implements Serializable {

    @Column(name = "part_no")
    private String partNo;

//    @Column(name = "question_no")
//    private Integer questionNo;

    @Column(name = "example_io")
    private String exampleIO; //list

    @Column(name = "question")
    private String question;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="lab_assignment_id")
    private LabAssignment labAssignment;

    @OneToMany(mappedBy = "labPart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UploadedLabPart> uploadedLabParts;

    @OneToMany(mappedBy = "labPart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TestCase> testCases;

    public List<Long> getTestCaseIDs() {
        List<Long> testCaseIDs = new ArrayList<>();
        List<TestCase> testCaseList = this.getTestCases();

        for (TestCase test: testCaseList) {
            testCaseIDs.add(test.getId());
        }

        return testCaseIDs;
    }
}
