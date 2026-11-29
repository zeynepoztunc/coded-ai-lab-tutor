package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "test_case")
@RequiredArgsConstructor
@Getter
@Setter
public class TestCase extends BaseModel implements Serializable {
    @Column(name = "type", nullable = true)
    private String type;

    @Column(name = "input", nullable = true)
    private String input;

    @Column(name = "output", nullable = true)
    private String output;

    @Column(name = "added_by", nullable = false)
    private String addedBy;

    @Column(name = "answer_key", nullable = true)
    private String answerKey;

    @ManyToOne
    @JoinColumn(name = "lab_part_id")
    private LabPart labPart;

    @Column(name = "file_upload_key", nullable = true)
    private String fileUploadKey;

    @ManyToOne
    @JoinColumn(name = "test_case_runner_id")
    private TestCaseRunner testCaseRunner;

    @Lob // file size sıkıntı çıkarabilir
    @Column(name = "generated_test_file", nullable = true)
    private byte[] generatedTestFile;
}
