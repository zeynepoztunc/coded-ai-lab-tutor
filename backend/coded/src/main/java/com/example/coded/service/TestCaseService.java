package com.example.coded.service;

import com.example.coded.exception.NotFoundException;
import com.example.coded.model.TestCase;
import com.example.coded.repository.TestCaseRepository;
import com.example.coded.repository.UniversityRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class TestCaseService {
    private final TestCaseRepository test_case_repository;
    //private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UniversityRepository universityRepository;
    private final OpenAIService openAIService;

    @Autowired
    public TestCaseService(TestCaseRepository test_case_repository, UniversityRepository universityRepository, OpenAIService openAIService) {
        this.test_case_repository = test_case_repository;
        this.universityRepository = universityRepository;
        this.openAIService = openAIService;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public TestCase addTestCase(TestCase test_case) throws JsonProcessingException {

        String key = openAIService.generateFileUploadKey( test_case);

        test_case.setFileUploadKey( key);

        return test_case_repository.save(test_case);
    }

    public List<TestCase> listAllTestCases() {
        return test_case_repository.findAll();
    }

    public List<TestCase> findTestCasesByLabPartIds(List<Long> labPartIds) {
        Optional<List<TestCase>> labTestCases = test_case_repository.findTestCaseByLabPartIdIn(labPartIds);
        return labTestCases.orElse(new ArrayList<>());
    }

    public TestCase updateTestCase(TestCase test_case) {
        // Make sure the updatedStop object has a valid ID
        if (test_case.getId() == null) {
            throw new IllegalArgumentException("Updated test_case must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (test_case_repository.existsById(test_case.getId())) {
            return test_case_repository.save(test_case);
        } else {
            throw new NotFoundException("TestCase with ID " + test_case.getId() + " is not found.");
        }

    }

    public void deleteTestCase(Long id) {
        TestCase test_case = test_case_repository.findById(id)
                .orElseThrow(() -> new NotFoundException("TestCase with the given ID is not found"));

        test_case_repository.delete(test_case);
    }

    public TestCase findTestCaseById(Long id) {
        return (TestCase) test_case_repository.findById(id).orElseThrow(() -> new NotFoundException("TestCase with the given ID is not found."));
    }


}