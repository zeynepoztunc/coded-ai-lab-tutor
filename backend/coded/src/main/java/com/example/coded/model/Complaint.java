package com.example.coded.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name="complaint")
@RequiredArgsConstructor
@Getter
@Setter
public class Complaint extends BaseModel implements Serializable {
    @Column(name = "is_reviewed",nullable = false)
    private boolean isReviewed;

    @Column(name = "is_accepted",nullable = false)
    private double isAccepted;

    @Column(name = "type",nullable = false)
    private String type;

    @Column(name = "body",nullable = false)
    private String body;

    @Column(name = "response",nullable = true)
    private String response;

    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @Column(name = "reviewed_date", nullable = false)
    private LocalDateTime reviewed_date;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "student_id")  // This is a column in the 'chat' table
    private Student student;
}

