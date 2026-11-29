package com.example.coded.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name="`ta`")
@RequiredArgsConstructor
@Getter
@Setter
@DiscriminatorValue("TA")
public class TA extends User implements Serializable {
    @Column(name = "has_grading_access",nullable = true)
    private boolean hasGradingAccess;

    @ManyToMany
    @JoinTable(
            name = "ta_section",
            joinColumns = @JoinColumn(name = "ta_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "section_id", referencedColumnName = "id")
    )
    private List<Section> taSectionList;
}

