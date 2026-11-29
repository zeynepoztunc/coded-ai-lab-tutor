package com.example.coded.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name="`tutor`")
@RequiredArgsConstructor
@Getter
@Setter
@DiscriminatorValue("TUTOR")
public class Tutor extends User implements Serializable {
    @Column(name = "has_grading_access",nullable = true)
    private boolean hasGradingAccess;

    @ManyToMany
    @JoinTable(
            name = "tutor_section",  //  join table
            joinColumns = @JoinColumn(name = "tutor_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "section_id", referencedColumnName = "id")
    )
    private List<Section> sectionList;
}
