package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "lab_analytics")
@RequiredArgsConstructor
@Getter
@Setter
public class LabAnalytics extends BaseModel implements Serializable {

    @Column(name = "lab_average", nullable = true)
    private double labAverage;

    @Column(name = "lab_deviation", nullable = true)
    private double labDeviation;

    @ElementCollection
    @CollectionTable(name = "popular_lab_questions", joinColumns = @JoinColumn(name = "lab_analytics_id"))
    @Column(name = "question")
    private List<String> mostPopularQuestions;

    @OneToOne(mappedBy = "labAnalytics", fetch = FetchType.LAZY)
    private LabAssignment labAssignment;


    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "course_analytics_id")
    private CourseAnalytics courseAnalytics;

}

