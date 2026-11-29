package com.example.coded.service;

import com.example.coded.controller.S3Controller;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.*;
import com.example.coded.repository.*;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;

import java.io.File;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;


@Service
public class TestCaseRunnerService {
    private final TestCaseRunnerRepository test_case_runner_repository;
    private final TestCaseRepository test_case_repository;
    private final LabAssignmentRepository lab_assignment_repository;
    private final UploadedLabRepository uploaded_lab_repository;
    private final UploadedLabPartRepository uploaded_lab_part_repository;
    private final UserRepository user_repository;
    private final S3Controller s3_controller;

    @Autowired
    public TestCaseRunnerService(TestCaseRunnerRepository test_case_runner_repository, TestCaseRepository test_case_repository, LabAssignmentRepository lab_assignment_repository, UploadedLabRepository uploaded_lab_repository, UploadedLabPartRepository uploaded_lab_part_repository, UserRepository user_repository, S3Controller s3_controller) {
        this.test_case_runner_repository = test_case_runner_repository;
        this.test_case_repository = test_case_repository;
        this.lab_assignment_repository = lab_assignment_repository;
        this.uploaded_lab_repository = uploaded_lab_repository;
        this.uploaded_lab_part_repository = uploaded_lab_part_repository;
        this.user_repository = user_repository;
        this.s3_controller = s3_controller;
    }

    public TestCaseRunner addTestCaseRunner(TestCaseRunner test_case_runner) {
        return test_case_runner_repository.save(test_case_runner);
    }

    public TestCaseRunner updateTestCaseRunner(TestCaseRunner test_case_runner) {
        if (test_case_runner.getId() == null) {
            throw new IllegalArgumentException("Updated test_case_runner must have a valid ID.");
        }

        if (test_case_runner_repository.existsById(test_case_runner.getId())) {
            return test_case_runner_repository.save(test_case_runner);
        } else {
            throw new NotFoundException("TestCaseRunner with ID " + test_case_runner.getId() + " is not found.");
        }
    }

    public void deleteTestCase(Long id) {
        TestCaseRunner test_case_runner = test_case_runner_repository.findById(id)
                .orElseThrow(() -> new NotFoundException("TestCaseRunner with the given ID is not found."));
        test_case_runner_repository.delete(test_case_runner);
    }

    public TestCaseRunner findTestCaseRunnerById(Long id) {
        return (TestCaseRunner) test_case_runner_repository.findById(id)
                .orElseThrow(() -> new NotFoundException("TestCaseRunner with the given ID is not found."));
    }

    public List<TestCaseRunner> listAllTestCaseRunners() {
        return test_case_runner_repository.findAll();
    }

    // 1 student, 1 lab part, all test cases for that lab part
    public void runAllTestsForLabPart(Long labPartId, Long studentId) {
        Optional<List<TestCase>> testCases = this.test_case_repository.findTestCaseByLabPartId(labPartId);

        if (testCases.isPresent()) {
            List<TestCase> testCaseList = testCases.get();
            for (TestCase testCase : testCaseList) {
                runTest(testCase.getId(), studentId);
            }
        }
    }

    // 1 student, 1 lab, multiple lab parts, multiple test cases
    public void runAllTestsForLab(Long labAssignmentId, Long studentId) {
        List<LabPart> labParts = this.lab_assignment_repository.findById(labAssignmentId).get().getLabParts();

        for (LabPart labPart : labParts) {
            runAllTestsForLabPart(labPart.getId(), studentId);
        }
    }

    // 1 lab, 1 lab part, 1 test case, all students
    public void runTestCaseForAllStudents(Long testCaseId) {
        List<User> users = user_repository.findAll();
        List<Student> students = users.stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .toList();

        for (Student student : students) {
            runTest(testCaseId, student.getId());
        }
    }

    // 1 lab, 1 lab part, multiple test cases, all students
    public void runAllTestsForLabPartAllStudents(Long labPartId) {
        List<User> users = user_repository.findAll();
        List<Student> students = users.stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .toList();

        for (Student student : students) {
            runAllTestsForLabPart(labPartId, student.getId());
        }
    }

    // 1 lab, multiple students, multiple lab parts, multiple test cases
    public void runAllTestsForLabAllStudents(Long labAssignmentId) {
        List<User> users = user_repository.findAll();
        List<Student> students = users.stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .toList();

        for (Student student : students) {
            runAllTestsForLab(labAssignmentId, student.getId());
        }
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // FUNDAMENTAL TEST CASE RUNNER FUNCTIONS
    // 1 student, 1 lab part, 1 lab assignment, 1 uploaded lab
    public boolean runTest(Long testCaseId, Long studentId) {
        Optional<TestCase> tc = this.test_case_repository.findById(testCaseId);
        Optional<User> user = this.user_repository.findById(studentId);

        if (tc.isPresent()) {
            TestCase testCase = tc.get();
            if (user.isPresent() && user.get() instanceof Student) {
                Student student = (Student) user.get();

                if (testCase.getType().equalsIgnoreCase("pytest")) {
                    Optional<List<UploadedLabPart>> uploadedLabParts = this.uploaded_lab_part_repository.findByLabPartId(testCase.getLabPart().getId());
                    UploadedLabPart uploadedLabPart = new UploadedLabPart();

                    for (UploadedLabPart u : uploadedLabParts.orElse(null)) {
                        if (u.getUploadedLab().getStudent().getId().equals(student.getId())) {
                            uploadedLabPart = u;
                            break;
                        }
                    }

                    if (uploadedLabPart != null) {
                        java.io.File tempFile = new File("temp.py");

                        try {

                            String fileKey = uploadedLabPart.getFileKey();

                            byte[] studentCode = s3_controller.getFromS3( fileKey);

                            byte[] generatedFile = s3_controller.getFromS3( testCase.getFileUploadKey());

                            prepareFile(tempFile, uploadedLabPart.getSourceCodeName());

                            String jsonFile = invokePytest(tempFile.getName()); // generated test case file => s3

                            // parse json
                            JsonObject resultFile = JsonParser.parseString(jsonFile).getAsJsonObject();

                            JsonObject report = resultFile.getAsJsonObject("report");
                            int passed_test_no = report.getAsJsonObject("summary").get("passed").getAsInt();
                            int failed_test_no = report.getAsJsonObject("summary").get("failed").getAsInt();
                            int totalTests = report.getAsJsonObject("summary").get("num_tests").getAsInt();

                            uploadedLabPart.setPassedNo(passed_test_no);
                            uploadedLabPart.setFailedNo(failed_test_no);
                            // passed test cases?

//                            if (failed_test_no > 0) {
//                                uploadedLabPart.setTestCaseResult("unsuccessful");
//                            } else if (passed_test_no > 0 && failed_test_no == 0) // passes_test_no == total_tests maybe??
//                            {
//                                uploadedLabPart.setTestCaseResult("successful");
//                            } else {
//                                uploadedLabPart.setTestCaseResult("successful");
//                            }
//                            else if(failed_test_no == 0 && passed_test_no == 0)
//                            {
//                                uploadedLabPart.setPassedTests("empty");
//                            }

//                            uploadedLabPart.setTestCaseResult(jsonFile);
                        } finally {
                            // Ensure the temporary file is deleted even in case of exceptions
                            boolean deleted = tempFile.delete();
                            return true;
                        }
                    } else {
                        throw new NotFoundException("UploadedLabPart could not be found for studentId: " + student.getId()
                                + " and testCaseId: " + testCase.getId());
                    }
                } else if (testCase.getType().equalsIgnoreCase("unitytest")) {
                    // to-do
                }

            } else {
                throw new NotFoundException("Student with ID " + studentId + " is not found!");
            }
        } else {
            throw new NotFoundException("Test Case with ID " + testCaseId + " is not found!");
        }
        return false;
    }
//

    ///////////////////////
//            Optional<List<UploadedLab>> uploadedLabs = this.uploaded_lab_repository.findUploadedLabByStudentId(student.getId());
//
//            if (uploadedLabs.isPresent()) {
//                for (UploadedLab uploadedLab : uploadedLabs.get()) {
//                    Optional<List<UploadedLabPart>> uploadedLabParts = this.uploaded_lab_part_repository.findUploadedLabPartsByUploadedLabId(uploadedLab.getId());
//
//                    if (uploadedLabParts.isPresent()) {
//                        List<UploadedLabPart> uploadedLabPartsList = uploadedLabParts.get();
//                        UploadedLabPart matchingLabPart = null;
//
//                        for (UploadedLabPart u_temp : uploadedLabPartsList) {
//                            if (u_temp.getLabPart() == test_case.getLabPart()) {
//                                matchingLabPart = u_temp;
//                                break;
//                            }
//                        }
//
//                        if (matchingLabPart == null) {
//                            System.out.println("No uploaded lab part found matching lab part for student: " + student.getId());
//                            return;
//                        }
//
//                        java.io.File temp = new File("temp.py");
//
//                        try {
//                            prepareFile(temp, matchingLabPart.getSourceCodeName());
//                            String jsonFile = invokePytest(temp.getName());
//                            matchingLabPart.setTestCaseResult(jsonFile);
//                        } finally {
//                            // Ensure the temporary file is deleted even in case of exceptions
//                            temp.delete();
//                        }
//                    }
//                }
//            }
//            Optional<List<UploadedLab>> uploadedLabs = this.uploaded_lab_repository.findUploadedLabByStudentId(student.getId());
//
//            if (uploadedLabs.isPresent()) {
//                for (UploadedLab uploadedLab : uploadedLabs.get()) {
//                    Optional<List<UploadedLabPart>> uploadedLabParts = this.uploaded_lab_part_repository.findUploadedLabPartByUploadedLabId(uploadedLab.getId());
//
//                    if (uploadedLabParts.isPresent()) {
//                        UploadedLabPart u = new UploadedLabPart();
//
//                        if (uploadedLabParts.isPresent()) {
//                            List<UploadedLabPart> uploadedLabPartsList = uploadedLabParts.get();
//                            for (UploadedLabPart u_temp : uploadedLabPartsList) {
//                                if (u_temp.getUploadedLab().getLabPart() == test_case.getLabPart()) {
//                                    u = u_temp;
//                                }
//                            }
//
//                            if (u == null) {
//                                System.out.println("No uploaded lab part found matching lab part for student: " + student.getId());
//                                return;
//                            }
//
//                            java.io.File temp = new File("temp.py");
//
//                            try {
//                                prepareFile(temp, u.getSourceCodeName());
//                                String jsonFile = invokePytest(temp.getName());
//                                u.setTestCaseResult(jsonFile);
//                            } finally {
//                                // Ensure the temporary file is deleted even in case of exceptions
//                                temp.delete();
//                            }
//                        }
//                    }
//                }
//            }
//        } else if (testCase.getType().equalsIgnoreCase("unitytest")) {
//            // to-do
//        }
//
//    }

    public static void prepareFile(java.io.File tempFile, String source_code_file) {
        try {
            // Create a writer to write to the temporary file
            PrintWriter writer = new PrintWriter(tempFile);

            // Read the content of the current file
            BufferedReader reader = new BufferedReader(new FileReader(source_code_file));
            String line;
            while ((line = reader.readLine()) != null) {
                // Write the content to the temporary file
                writer.println(line);
            }
            reader.close();
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String invokePytest(String file_name) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder("pytest", "--json=report.json", file_name);
            Process process = processBuilder.start();

            // Read output from the subprocess
//            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
//            String line;
//            while ((line = reader.readLine()) != null) {
//                System.out.println(line);
//            }

            // Wait for the process to complete
            int exitCode = process.waitFor();
            System.out.println("Pytest exit code: " + exitCode);

            // If Pytest ran successfully (exit code 0), convert output to JSON
            if (exitCode == 0) {
                return convertPytestOutputToJson();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private static String convertPytestOutputToJson() {
        StringBuilder jsonOutput = new StringBuilder();
        try {
            Path tempDir = Files.createTempDirectory("pytest");

            ProcessBuilder processBuilder = new ProcessBuilder("pytest", "--json", tempDir.resolve("report.json").toString());
//            ProcessBuilder processBuilder = new ProcessBuilder("jq", "-r", ".", "report.json");
            Process process = processBuilder.start();

            // Read output from the subprocess
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                jsonOutput.append(line).append("\n");
            }

            // Wait for the process to complete
            int exitCode = process.waitFor();
            System.out.println("JSON conversion exit code: " + exitCode);

            if (exitCode == 0) {
                return new String(Files.readAllBytes(Paths.get("report.json")));
            }

//            return jsonOutput.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
