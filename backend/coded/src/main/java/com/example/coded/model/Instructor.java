package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name="`instructor`")
@RequiredArgsConstructor
@Getter
@Setter
@DiscriminatorValue("INSTRUCTOR")
public class Instructor extends User implements Serializable {
    //@JsonIgnore
    //@JsonBackReference
    @ManyToMany
    @JoinTable(
            name = "instructor_course",
            joinColumns = @JoinColumn(name = "instructor_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "course_id", referencedColumnName = "id")
    )
    private List<Course> courseList;

    @OneToMany(mappedBy = "coordinator")
    private List<Course> coordinatorList;
}
