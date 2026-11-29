package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name="`course`")
@RequiredArgsConstructor
@Getter
@Setter
public class Course extends BaseModel implements Serializable {

    // ta ve tutor sayısı tutabiliriz

    @Column(name = "course_code",nullable = false)
    private String courseCode;

    @Column(name = "course_name",nullable = false,unique=true)
    private String courseName;
    
    @Column(name = "semester",nullable = false)
    private String semester;

    @Column(name = "language")
    private String language;

    @Column(name = "number_of_sections", nullable = false)
    private Integer noOfSections;

    @Column(name = "voice_response_enabled", nullable = true)
    private boolean voice_response_enabled;

    @Column(name = "upload_key")
    private String uploadKey;

    //@JsonIgnore
    //@JsonManagedReference
    @ManyToMany(mappedBy = "courseList")
    private List<Instructor> instructors;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "coordinator_id")
    private Instructor coordinator;

    @JsonIgnore
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Section> sections;

    //@JsonBackReference
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "university_id")
    private University university;

    @JsonIgnore//is this on the correct side?
    @ManyToMany
    @JoinTable(
            name = "course_graders",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<User> graders;

}
