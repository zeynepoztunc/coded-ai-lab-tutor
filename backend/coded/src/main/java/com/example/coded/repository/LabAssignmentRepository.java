package com.example.coded.repository;

import com.example.coded.model.LabAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface LabAssignmentRepository extends JpaRepository<LabAssignment, Long> {
    //List<LabAssignment> findByCourseId(Long courseId);
    @Query("SELECT la FROM LabAssignment la LEFT JOIN FETCH la.uploadedLabs WHERE la.id = :id")
    Optional<LabAssignment> findByIdWithUploadedLabs(@Param("id") Long id);
}
