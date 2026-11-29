package com.example.coded.repository;

import com.example.coded.model.CodeAnalysis;
import com.example.coded.model.UploadedLab;
import jakarta.persistence.Column;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CodeAnalysisRepository extends JpaRepository<CodeAnalysis, Long> {

    /*
    @Query("SELECT c FROM CodeAnalysis c WHERE c.studentId = :student_id")
    Optional<List<CodeAnalysis>> findCodeAnalysisByStudentIdAndLabId(@Param("student_id") Long studentId);
*/
}
