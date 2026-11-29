package com.example.coded.controller;

import com.example.coded.dto.GradingDto;
import com.example.coded.dto.UploadedLabDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.LabAssignment;
import com.example.coded.model.Student;
import com.example.coded.model.UploadedLab;
import com.example.coded.repository.CourseRepository;
import com.example.coded.repository.LabAssignmentRepository;
import com.example.coded.repository.UserRepository;
import com.example.coded.security.jwt.JwtUtils;
import com.example.coded.service.UploadedLabService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.example.coded.dto.UploadedLabDTO.fromEntity;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/uploadedLab")
public class UploadedLabController {
    private final UploadedLabService uploaded_lab_service;
    @Autowired
    private JwtUtils jwtUtils;
    private final LabAssignmentRepository lab_assignment_repository;
    private final UserRepository student_repository;


    public UploadedLabController(UploadedLabService uploaded_lab_service, LabAssignmentRepository labAssignmentRepository, UserRepository studentRepository) {
        this.uploaded_lab_service = uploaded_lab_service;
        lab_assignment_repository = labAssignmentRepository;
        student_repository = studentRepository;
    }

    @GetMapping("/studentLabAssignment/{labAssignmentId}")
    public ResponseEntity<UploadedLabDTO> getUploadedLabForStudent(
            @PathVariable Long labAssignmentId,
            @AuthenticationPrincipal UserDetails userDetails,
            HttpServletRequest request) { // Inject HttpServletRequest here

        String token = extractJwtFromRequest(request);
        if (token == null) {
            // Handle the case where the token is missing or invalid
            return ResponseEntity.badRequest().body(null); // Adjust based on your error handling strategy
        }

        Long studentId;
        try {
            studentId = jwtUtils.getUserIdFromJwtToken(token);
        } catch (Exception e) {
            // Log the exception and handle the error appropriately
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
        //for this lab and this student, find the uploaded lab
        UploadedLabDTO uploadedLabDTO = uploaded_lab_service.getUploadedLabForStudent(labAssignmentId, studentId);
        System.out.println("uploaded lab get method" +uploadedLabDTO.getUploadKey()  );
        return ResponseEntity.ok(uploadedLabDTO);
    }

    private String extractJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UploadedLabDTO> getUploadedLabById(@PathVariable("id") int id) {
        try {
            UploadedLab uploadedLab = uploaded_lab_service.findUploadedLabById((long) id);
            UploadedLabDTO uploadedLabDTO = fromEntity(uploadedLab);
            System.out.println("the id of the dto of the uploaded lab is: " +uploadedLabDTO.getId());
            return new ResponseEntity<>(uploadedLabDTO, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/lab/{labAssignmentId}")
    public ResponseEntity<List<UploadedLabDTO>> getAllUploadedLabsForLabAssignment(@PathVariable Long labAssignmentId) {
        try {
            List<UploadedLabDTO> uploadedLabDTOS = uploaded_lab_service.findAllUploadedLabsFromLabId(labAssignmentId);
            return new ResponseEntity<>(uploadedLabDTOS, HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    /*  @PostMapping
      public ResponseEntity<UploadedLabDTO> addUploadedLab(@RequestBody UploadedLab university){

          UploadedLab newUploadedLab = uploaded_lab_service.addUploadedLab(university);
          return new ResponseEntity<>(UploadedLabDTO.fromEntity(newUploadedLab), HttpStatus.CREATED);
      }*/
    @PostMapping
    public ResponseEntity<UploadedLabDTO> addUploadedLab(@RequestBody UploadedLabDTO uploadedLabDto) {
        // Convert DTO to Entity
        UploadedLab uploadedLab = convertToEntity(uploadedLabDto);

        // Process the entity using the service layer
        UploadedLab newUploadedLab = uploaded_lab_service.addUploadedLab(uploadedLab);

        // Convert the saved entity back to DTO using the existing fromEntity method
        UploadedLabDTO newUploadedLabDto = UploadedLabDTO.fromEntity(newUploadedLab);
        System.out.println("new uploaded lab dto upload key is" + newUploadedLabDto.getUploadKey());
        // Return the newly created UploadedLabDTO
        return new ResponseEntity<>(newUploadedLabDto, HttpStatus.CREATED);
    }

    private UploadedLab convertToEntity(UploadedLabDTO uploadedLabDto) {
        UploadedLab uploadedLab = new UploadedLab();

        //uploadedLab.setId(uploadedLabDto.getId());// do we need this
        uploadedLab.setUpload_key(uploadedLabDto.getUploadKey());
        uploadedLab.setPlagiarised(uploadedLabDto.isPlagiarised());
        uploadedLab.setSimilarityRate(uploadedLabDto.getSimilarityRate());
        uploadedLab.setFeedback(uploadedLabDto.getFeedback());
        uploadedLab.setSubmission_status(uploadedLabDto.isSubmissionStatus());
        uploadedLab.setGrade(uploadedLabDto.getGrade());
        uploadedLab.set_graded(uploadedLabDto.isGraded());
        uploadedLab.setSource_code_name(uploadedLabDto.getSourceCodeName());
        uploadedLab.setSubmission_date(uploadedLabDto.getSubmissionDate());
        uploadedLab.setLast_modified(uploadedLabDto.getLastModified());
        uploadedLab.setGraded_on(uploadedLabDto.getGradedOn());
        uploadedLab.setAddedBy("student upload process");

        // Handling relationships
        // Assuming the DTO carries the ID for the student, labAssignment, and codeAnalysis
        if (uploadedLabDto.getStudentId() != null) {
            CourseRepository studentRepository;
            Student student = (Student) student_repository.findById(uploadedLabDto.getStudentId())
                    .orElseThrow(() -> new RuntimeException("Student not found with ID: " + uploadedLabDto.getStudentId()));
            uploadedLab.setStudent(student);
        }

        if (uploadedLabDto.getLabAssignmentId() != null) {
            System.out.println("lab assignment id isnt null inside the controller");
            CourseRepository labAssignmentRepository;
            LabAssignment labAssignment = lab_assignment_repository.findById(uploadedLabDto.getLabAssignmentId())
                    .orElseThrow(() -> new RuntimeException("Lab Assignment not found with ID: " + uploadedLabDto.getLabAssignmentId()));
            uploadedLab.setLabAssignment(labAssignment);
        }
/*
        if (uploadedLabDto.getCodeAnalysisId() != null) {
            CodeAnalysis codeAnalysis = codeAnalysisRepository.findById(uploadedLabDto.getCodeAnalysisId())
                    .orElseThrow(() -> new RuntimeException("Code Analysis not found with ID: " + uploadedLabDto.getCodeAnalysisId()));
            uploadedLab.setCodeAnalysis(codeAnalysis);*/


        return uploadedLab;
    }


    @PutMapping
    public ResponseEntity<UploadedLab> updateUploadedLab(@RequestBody GradingDto gradingDTO) {
        try {
            UploadedLab newUploadedLab = uploaded_lab_service.updateUploadedLab(gradingDTO);
            return new ResponseEntity<>(newUploadedLab, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUploadedLab(@PathVariable("id") int id) {
        try {
            uploaded_lab_service.deleteUploadedLab((long) id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}