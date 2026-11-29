package com.example.coded.repository;

import com.example.coded.model.UploadedLabPart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UploadedLabPartRepository extends JpaRepository<UploadedLabPart, Long> {
    Optional<List<UploadedLabPart>> findUploadedLabPartsByUploadedLabId(Long id);

//    Optional<UploadedLabPart> findByLabPartIdAndStudentId(Long labPartId, Long studentId);
    Optional<List<UploadedLabPart>> findByLabPartId(Long labPartId);


}
