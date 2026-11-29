package com.example.coded.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "course_analytics")
@RequiredArgsConstructor
@Getter
@Setter
public class CourseAnalytics extends BaseModel implements Serializable {

    @Column(name = "course_average", nullable = true)
    private double courseAverage;

    @Column(name = "course_deviation", nullable = true)
    private double courseDeviation;

    @OneToMany(mappedBy = "courseAnalytics", cascade = CascadeType.ALL, orphanRemoval = true)//is this correct?
    private List<LabAnalytics> allAnalytics;


}

