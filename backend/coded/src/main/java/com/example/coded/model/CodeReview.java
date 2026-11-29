package com.example.coded.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name="code_review")
@RequiredArgsConstructor
@Getter
@Setter
public class CodeReview extends BaseModel implements Serializable {


    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "uploaded_lab_id")
    private UploadedLab uploadedLabs;

    @Column(name = "comment", nullable = true)
    private String comment;

    @Column(name = "code_review_id", nullable = false, unique=true)
    private Long codeReviewId;

    @Column(name = "line_of_code", nullable = true)
    private long lineOfCode;

    @ManyToOne
    @JoinColumn(name = "who_commented")
    private User whoCommented;

    @ManyToOne
    @JoinColumn(name = "commented_on")
    private User commentedOn;

    @Column(name = "code_file_key", nullable = true)
    private String codeFileKey;

    /*
    @Column(name="seen", nullable = true)
    private boolean seen;*/

}
