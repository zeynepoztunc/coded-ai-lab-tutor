package com.example.coded.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "test_case_runner")
@RequiredArgsConstructor
@Getter
@Setter
public class TestCaseRunner extends BaseModel implements Serializable {

    @OneToMany(mappedBy = "testCaseRunner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TestCase> testCases;

    @OneToMany(mappedBy = "testCaseRunner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UploadedLabPart> uploadedLabParts;

}
