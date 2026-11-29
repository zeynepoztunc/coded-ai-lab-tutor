package com.example.coded.repository;

import com.example.coded.dto.FileDTO;
import com.example.coded.model.File;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FileRepository extends JpaRepository<File,Long> {
    @Query("SELECT new com.example.coded.dto.FileDTO(f.id, f.filename, f.size) FROM File f WHERE f.id = :id")
    Optional<FileDTO> findFileDTOById(Long id);

}
