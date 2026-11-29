package com.example.coded.repository;

import com.example.coded.model.Course;
import com.example.coded.model.Instructor;
import com.example.coded.model.TA;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TARepository extends JpaRepository<TA,Long> {
    @Override
    Optional<TA> findById( Long id);
}
