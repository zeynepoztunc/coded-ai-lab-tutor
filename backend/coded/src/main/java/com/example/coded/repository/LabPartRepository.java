package com.example.coded.repository;

import com.example.coded.model.Course;
import com.example.coded.model.LabPart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LabPartRepository extends JpaRepository<LabPart, Long> {
    Optional<List<LabPart>> findByLabAssignmentId(Long id);
}
