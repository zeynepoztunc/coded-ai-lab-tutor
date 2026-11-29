package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import com.example.coded.model.LabPart;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "`uploaded_lab_assignment`")
@RequiredArgsConstructor
@Getter
@Setter
public class UploadedLab extends BaseModel implements Serializable {
    @Column(name = "is_plagiarised", nullable = false, columnDefinition = "boolean default false")
    private boolean isPlagiarised;

    @Column(name = "similarity_rate", nullable = false, columnDefinition = "double precision default 0")
    private double similarityRate;//highest similarity rate for now

    @Column(name = "feedback", nullable = true)
    private String feedback;

    @Column(name = "upload_key")
    private String upload_key;

    @Column(name = "submission_status", nullable = true)
    private boolean submission_status;

    @Column(name = "grade", nullable = true)
    private Double grade;

    @Column(name = "is_graded", nullable = false)
    private boolean is_graded;

    /////////// CHECK AGAIN ///////////////////
    @Column(name = "source_code", nullable = true)
    private byte[] source_code;

    @Column(name = "source_code_file_name", nullable = true)
    private String source_code_name;
    ///////////////////////////////////////////

    @Column(name = "submission_date", nullable = true)
    private LocalDateTime submission_date;

    @Column(name = "last_modified", nullable = true)
    private LocalDateTime last_modified;

    @Column(name = "graded_on", nullable = true)
    private LocalDateTime graded_on;

    @ManyToOne
    @JoinColumn(name = "graded_by_id")
    private User graded_by;


    @ManyToOne
    @JoinColumn(name = "lab_assignment_id",nullable = false)
    private LabAssignment labAssignment;

    @OneToOne
    @JoinColumn(name = "code_analysis_id", nullable = true)
    private CodeAnalysis codeAnalysis;

    @OneToMany(mappedBy = "uploadedLabs", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<CodeReview> codeReviews;


    @ManyToOne
    @JoinColumn(name = "student_id",nullable = false)
    private Student student;

    @OneToMany(mappedBy = "uploadedLab", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    List<UploadedLabPart> uploadedLabParts;

    public List<Long> getUploadedLabPartIDs() {
        List<Long> uploadedLabPartIDs = new ArrayList<>();
        List<UploadedLabPart> uploadedLabPartList = this.getUploadedLabParts();

        if(uploadedLabParts != null ) {
            for (UploadedLabPart uLabPart : uploadedLabPartList) {
                uploadedLabPartIDs.add(uLabPart.getId());
            }
        }
        return uploadedLabPartIDs;
    }

}
