package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

@Entity
@Table(name="department")
@RequiredArgsConstructor
@Getter
@Setter
public class Department extends BaseModel implements Serializable {

    @Column(name = "name",nullable = false)
    private String name;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "university_id")
    private University university;

}