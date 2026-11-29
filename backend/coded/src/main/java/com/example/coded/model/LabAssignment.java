package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lab_assignment")
@RequiredArgsConstructor
@Getter
@Setter
public class LabAssignment extends BaseModel implements Serializable {
    @Column(name = "lab_no", nullable = false)
    private Integer labNo;

    @Column(name = "deadline", nullable = false)
    private LocalDateTime deadline;

    @Column(name = "publish_time")
    private LocalDateTime publish_time;

    @Column(name = "version", nullable = false)
    private String version;

    @Column(name = "plag_check", nullable = true)
    private boolean plagCheck;

    @Column(name = "objective", nullable = true)
    private String objective;

    @Column(name = "partial_points", nullable = true)
    private boolean partialPoints;

    @Column(name = "no_of_parts", nullable = false)
    private Integer noOfParts;

    @Column(name = "similarity_rate", nullable = true)
    private double similarityRate;

    @Column(name = "code_analyzer", nullable = true)
    private boolean codeAnalyzer;

    @Column(name = "late_submission", nullable = true)
    private boolean lateSubmission;

    @Column(name = "late_policy_rate", nullable = true)
    private double latePolicyRate;

    @Column(name = "auto_grading", nullable = true)
    private boolean autoGrading;

    @Column(name = "view_test_case_result", nullable = true)
    private boolean viewTestCaseResult;

    @Column(name = "late_policy_interval", nullable = true)
    private String latePolicyInterval;

    @Column(name = "upload_key")
    private String upload_key;

    @Column(name = "file_name")
    private String file_name;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "lab_analytics_id", nullable = true)
    private LabAnalytics labAnalytics;//if a lab is deleted delete its analytics too(cascade type)
    //assignmentta analytic null olursa analytic tablosundan o analytic silinir

    @OneToMany(mappedBy = "labAssignment", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LabPart> labParts;

//    @OneToMany(mappedBy = "labAssignment", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<TestCase> testCases;


    @JsonIgnore
    @ManyToMany(mappedBy = "labList")
    private List<Section> sections;

    @OneToMany(mappedBy = "labAssignment", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UploadedLab> uploadedLabs;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "file_id", referencedColumnName = "id", nullable = true)
    private File labFile;

    public List<Long> getLabPartIDs() {
        List<Long> labPartIDs = new ArrayList<>();
        if (labParts != null) {
            for (LabPart labPart : labParts) {
                labPartIDs.add(labPart.getId());
            }
        }
        return labPartIDs;
    }



//    public List<Long> getUploadedLabIDs() {
//        List<Long> uploadedLabIDs = new ArrayList<>();
//        List<UploadedLab> uploadedLabList = this.getUploadedLabs();
//
//        for (UploadedLab uLab : uploadedLabList) {
//            uploadedLabIDs.add(uLab.getId());
//        }
//
//        return uploadedLabIDs;
//    }
}
