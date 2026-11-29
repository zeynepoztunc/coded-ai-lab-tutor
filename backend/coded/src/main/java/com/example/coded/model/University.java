package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name="university")
@RequiredArgsConstructor
@Getter
@Setter
public class University extends BaseModel implements Serializable {

    @Column(name = "name",nullable = false)
    String name;

    @Column(name = "address",nullable = false)
    String address;

    @JsonManagedReference
    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Course> courses;

    @JsonManagedReference
    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<User> users;

    @JsonManagedReference
    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Department> departments;
}
