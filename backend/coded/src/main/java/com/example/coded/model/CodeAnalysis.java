package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="code_analysis")
@RequiredArgsConstructor
@Getter
@Setter
public class CodeAnalysis  extends BaseModel implements Serializable {


    @OneToOne(mappedBy = "codeAnalysis", cascade = CascadeType.ALL, orphanRemoval = true)
    private UploadedLab uploadedLabs;

    @Column(name = "s3FileKey", nullable = true)
    private String s3FileKey;

    @Column(name = "code_analyssi_id", nullable = true)
    private Long codeAnalysisId;

    @Column(name = "analysis_results", nullable = true)
    private String analysis_results;

    @Column(name = "date", nullable = true)
    private LocalDateTime uploadDate;

    @Column(name = "analyzed", nullable = true)
    private boolean analyzed;
    /*
    hata veriyor bunu acinda
    @Column(name = "code_analysis_id", nullable = true)
    private Long code_analysis_id;
     */

    @JoinColumn(name = "student_id",nullable = true)
    private Long student;


}
