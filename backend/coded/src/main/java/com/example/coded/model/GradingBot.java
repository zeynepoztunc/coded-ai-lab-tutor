package com.example.coded.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name="grading_bot")
@RequiredArgsConstructor
@Getter
@Setter
public class GradingBot extends BaseModel implements Serializable {

    //most pop question, all submitted eksik

    @Column(name = "grade",nullable = false)
    private int grade;

    @Column(name = "explanation",nullable = true)
    private String explanation;

}

