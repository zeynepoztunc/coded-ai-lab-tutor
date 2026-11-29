package com.example.coded.repository;

import com.example.coded.model.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestCaseRepository extends JpaRepository<TestCase, Long> {
    Optional<List<TestCase>> findTestCaseByLabPartId(Long id);
    Optional<List<TestCase>> findTestCaseByLabPartIdIn(List<Long> ids);
}
