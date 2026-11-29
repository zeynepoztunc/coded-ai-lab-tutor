package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.io.Serializable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import java.util.List;
@Entity
@Table(name="`user`")
@RequiredArgsConstructor
@Getter
@Setter
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
public class User extends BaseModel implements Serializable
{

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "surname",nullable = false)
    private String surname;

    @Column(name = "email",nullable = false,unique=true)
    private String email;

    @Column(name = "password",nullable = false)
    private String password;

    @Column(name = "school_id",nullable = false,unique=true)
    private Long school_id;

    @Column(name = "department",nullable = false)
    private String department;

    @Column(name = "api_key",nullable = true)
    private String api_key;

    //@JsonBackReference
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "university_id")
    private University university;

    @JsonIgnore
    @ManyToMany(mappedBy = "graders")
    private List<Course> courses;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<File> files;

    public String getFullName() {
        return name + " " + surname;
    }


}
