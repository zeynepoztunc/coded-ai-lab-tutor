package com.example.coded.model;

import com.example.coded.dto.LabAssignmentDTO;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name="section")
@RequiredArgsConstructor
@Getter
@Setter
public class Section extends BaseModel implements Serializable {

    //students,lablist eksik-fk olucak?
    //ta tutor eksik

    @Column(name = "number",nullable = false)
    private String number;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToMany(mappedBy = "sections")
    private List<Student> students;

    @JsonIgnore
    @ManyToMany(mappedBy = "sectionList")
    private List<Tutor> tutors;

    @JsonIgnore
    @ManyToMany(mappedBy = "taSectionList")
    private List<TA> tas;

    //@OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true)
    //private List<LabAssignment> labs;

    @ManyToMany
    @JoinTable(
            name = "section_lab",  // the join table
            joinColumns = @JoinColumn(name = "section_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "lab_id", referencedColumnName = "id")
    )
    private List<LabAssignment> labList;
}

