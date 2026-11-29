package com.example.coded.model;

import jakarta.persistence.MappedSuperclass;

import java.io.Serializable;
import java.time.LocalDateTime;
import jakarta.persistence.*;

@MappedSuperclass
public class BaseModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;

    @Column(name = "entry_date", nullable = false)
    private LocalDateTime creationDate = LocalDateTime.now();

    @Column(name = "added_by", nullable = false)
    private String addedBy;

    public BaseModel(String addedBy,boolean isActive,LocalDateTime creationDate) {
        this.addedBy = addedBy;
        this.isActive=isActive;
        this.creationDate= creationDate;
    }
    public BaseModel(){

    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public String getAddedBy() {
        return addedBy;
    }

    public void setAddedBy(String addedBy) {
        this.addedBy = addedBy;
    }
    public boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(boolean active) {
        isActive = active;
    }

    public void setId(Long id) {
        this.id = id;
    }
}