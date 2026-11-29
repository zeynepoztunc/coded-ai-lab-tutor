package com.example.coded.controller;

import com.example.coded.dto.TestCaseRunnerDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.TestCaseRunner;
import com.example.coded.service.TestCaseRunnerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/testCaseRunner")
public class TestCaseRunnerController {
    private final TestCaseRunnerService testCaseRunnerService;

    public TestCaseRunnerController(TestCaseRunnerService testCaseRunnerService) {
        this.testCaseRunnerService = testCaseRunnerService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<TestCaseRunnerDTO> getTestCaseRunner(@PathVariable("id") Long id) {
        try {
            TestCaseRunner testCaseRunner = testCaseRunnerService.findTestCaseRunnerById(id);
            TestCaseRunnerDTO dto = TestCaseRunnerDTO.fromEntity(testCaseRunner);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public ResponseEntity<List<TestCaseRunnerDTO>> getAllTestCaseRunners() {
        List<TestCaseRunner> testCaseRunners = testCaseRunnerService.listAllTestCaseRunners();
        List<TestCaseRunnerDTO> testCaseRunnerDTOS = new ArrayList<>();

        try {
            for (TestCaseRunner tcr : testCaseRunners) {
                testCaseRunnerDTOS.add(TestCaseRunnerDTO.fromEntity(tcr));
            }

            return new ResponseEntity<>(testCaseRunnerDTOS, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<TestCaseRunnerDTO> addTestCaseRunner(@RequestBody TestCaseRunner testCaseRunner) {
        TestCaseRunner newTCR = testCaseRunnerService.addTestCaseRunner(testCaseRunner);
        TestCaseRunnerDTO dto = TestCaseRunnerDTO.fromEntity(newTCR);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<TestCaseRunnerDTO> updateTestCaseRunner(@RequestBody TestCaseRunner testCaseRunner) {
        try {
            TestCaseRunner tcr = testCaseRunnerService.updateTestCaseRunner(testCaseRunner);
            TestCaseRunnerDTO dto = TestCaseRunnerDTO.fromEntity(tcr);
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteTestCaseRunner(@PathVariable("id") Long id) {
        try {
            testCaseRunnerService.deleteTestCase(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // run a single test case for a single uploaded lab part
    @PostMapping("/oneTestCase")
    public ResponseEntity<?> runOneTest(@RequestParam("testCaseId") Long testCaseId, @RequestParam("studentId") Long studentId) {
        boolean run = this.testCaseRunnerService.runTest(testCaseId, studentId);

        if (run) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        // access json file from s3
    }

    // might have missing button in the front
    // run all the test cases for a lab part for a single student
    @PostMapping("/labPartTests")
    public void runLabPartAllTests(@RequestParam Long labPartId, @RequestParam Long studentId) {
        this.testCaseRunnerService.runAllTestsForLabPart(labPartId, studentId);

        // s3
    }

    // run all test cases for a single lab assignment of a single student
    @PostMapping("/labAssignmentTests")
    public void runLabAssignmentAllTests(@RequestParam Long labAssignmentId, @RequestParam Long studentId) {
        this.testCaseRunnerService.runAllTestsForLab(labAssignmentId, studentId);

        // s3
    }

    // run a single test case for all student submissions
    @PostMapping("/testCaseAllStudents")
    public void runTestCaseAllStudents(@RequestParam Long testCaseId) {
        this.testCaseRunnerService.runTestCaseForAllStudents(testCaseId);

        // s3
    }

    // run all test cases for a single lab part
    @PostMapping("/labPartAllTests")
    public void runLabPartAllTests(@RequestParam Long labPartId) {
        this.testCaseRunnerService.runAllTestsForLabPartAllStudents(labPartId);

        // s3
    }

    // run all tests for all students in a single lab assignment
    @PostMapping("/allTests")
    public ResponseEntity<?> runAllTests(@RequestParam("labId") Long labAssignmentId) {
        this.testCaseRunnerService.runAllTestsForLabAllStudents(labAssignmentId);
        return new ResponseEntity<>(HttpStatus.OK);

        // s3
    }


//    @PostMapping("/oneStudentAllTests")
//    public void runStudentsTests(@RequestBody Long )
}
