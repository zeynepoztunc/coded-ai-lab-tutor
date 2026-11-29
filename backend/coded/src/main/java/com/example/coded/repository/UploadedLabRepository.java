package com.example.coded.repository;

import com.example.coded.model.UploadedLab;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UploadedLabRepository extends JpaRepository<UploadedLab, Long> {
    Optional<List<UploadedLab>> findUploadedLabByStudentId(Long id);

    Optional<List<UploadedLab>> findUploadedLabByLabAssignmentId(Long id);
    @Query("SELECT ul FROM UploadedLab ul WHERE ul.labAssignment.id = :lab_assignment_id AND ul.student.id = :student_id")
    Optional<UploadedLab> findByLabAssignmentIdAndStudentId(@Param("lab_assignment_id") Long labAssignmentId,@Param("student_id") Long studentId);
}
