package com.example.coded.controller;

import com.example.coded.dto.LabAssignmentDTO;
import com.example.coded.dto.LabPartDTO;
import com.example.coded.dto.TestCaseDTO;
import com.example.coded.dto.UploadedLabDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.*;
import com.example.coded.service.CourseService;
import com.example.coded.service.LabAssignmentService;
import com.example.coded.service.SectionService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/lab_assignment")
public class LabAssignmentController {
    private final LabAssignmentService lab_assignment_service;
    private CourseService courseService;
    private SectionService sectionService;


    public LabAssignmentController(LabAssignmentService lab_assignment_service, CourseService courseService, SectionService sectionService) {
        this.lab_assignment_service = lab_assignment_service;
        this.courseService = courseService;
        this.sectionService = sectionService;

    }
   /* @GetMapping("/course/{courseId}")
    public ResponseEntity<List<LabAssignmentDTO>> getLabAssignmentsByCourse(@PathVariable Long courseId) {
        try {
            List<LabAssignment> labAssignments = courseService.findLabAssignmentsByCourseId(courseId);
            // Convert labAssignments to DTOs if necessary
            List<LabAssignmentDTO> labAssignmentDTOs = labAssignments.stream()
                    .map(this::convertToDTO) // Assuming you have a method to convert entities to DTOs
                    .collect(Collectors.toList());
            return ResponseEntity.ok(labAssignmentDTOs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Conversion method, implement accordingly
    private LabAssignmentDTO convertToDTO(LabAssignment labAssignment) {
        // Convert labAssignment to LabAssignmentDTO
        return new LabAssignmentDTO();
    }*/
   @GetMapping("/{courseId}/lab_assignments")
   public ResponseEntity<List<LabAssignmentDTO>> getLabAssignmentsByCourseId(@PathVariable Long courseId) {
       List<LabAssignmentDTO> labAssignmentDTOs = courseService.findLabAssignmentsByCourseId(courseId);
       return ResponseEntity.ok(labAssignmentDTOs);
   }

    @GetMapping
    public ResponseEntity<List<LabAssignment>> getAllLabAssignments() {
        List<LabAssignment> lab_assignments = lab_assignment_service.listAllLabAssignments();
        return new ResponseEntity<>(lab_assignments, HttpStatus.OK);
    }

    /*@GetMapping("/{id}")
    public ResponseEntity<LabAssignment> getLabAssignmentById(@PathVariable("id") Long id) {
        try {
            LabAssignment lab_assignment = lab_assignment_service.findLabAssignmentById(id);
            return new ResponseEntity<>(lab_assignment, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<LabAssignment>(HttpStatus.BAD_REQUEST);
        }
    }*/
    @GetMapping("/{id}")
    public ResponseEntity<LabAssignmentDTO> getLabAssignmentById(@PathVariable("id") Long id) {
        try {
            LabAssignment labAssignment = lab_assignment_service.findLabAssignmentById(id);
            LabAssignmentDTO labAssignmentDTO = LabAssignmentDTO.fromEntity(labAssignment);
            return new ResponseEntity<>(labAssignmentDTO, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}/num_parts")
    public ResponseEntity<Integer> getNoOfParts(@PathVariable("id") Long id) {
        try {
            LabAssignment labAssignment = lab_assignment_service.findLabAssignmentById(id);
            LabAssignmentDTO labAssignmentDTO = LabAssignmentDTO.fromEntity(labAssignment);
            int noOfParts = labAssignmentDTO.getNoOfParts(); // Retrieve the noOfParts field

            return ResponseEntity.ok(noOfParts); // Return the noOfParts value directly
        } catch (NotFoundException ex) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{labId}/lab_parts")
    public ResponseEntity<List<LabPartDTO>> getLabParts( @PathVariable Long labId) {
        try {
            // Retrieve the lab assignment based on the provided lab ID
            LabAssignment labAssignment = lab_assignment_service.findLabAssignmentById(labId);
            List<LabPartDTO> labPartDTOS = new ArrayList<>();


            if (labAssignment == null) {
                // If no lab assignment found with the provided ID, return 404 Not Found
                return ResponseEntity.notFound().build();
            }

            // Extract lab parts from the lab assignment and return them
            List<LabPart> labParts = labAssignment.getLabParts();

            for (LabPart lb : labParts) {
                    labPartDTOS.add(LabPartDTO.fromEntity(lb));
                }


            return ResponseEntity.ok(labPartDTOS);
        } catch (Exception e) {
            // If an exception occurs, return 500 Internal Server Error
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{labId}/test_cases")
    public ResponseEntity<List<TestCaseDTO>> getTestCases(@PathVariable Long labId) {
        try {
            // Retrieve the lab assignment based on the provided lab ID
            LabAssignment labAssignment = lab_assignment_service.findLabAssignmentById(labId);

            if (labAssignment == null) {
                // If no lab assignment found with the provided ID, return 404 Not Found
                return ResponseEntity.notFound().build();
            }

            // Extract test cases from the lab assignment and return them
            List<LabPart> labParts = labAssignment.getLabParts();
            List<TestCaseDTO> testCases = new ArrayList<>();

            for (LabPart labPart : labParts) {
                List<TestCase> partTestCases = labPart.getTestCases();
                for (TestCase testCase : partTestCases) {
                    testCases.add(TestCaseDTO.fromEntity(testCase));
                }
            }

            return ResponseEntity.ok(testCases);
        } catch (Exception e) {
            // If an exception occurs, return 500 Internal Server Error
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @GetMapping("/{id}/uploaded-labs")
    public ResponseEntity<List<UploadedLabDTO>> getUploadedLabsForLabAssignment(@PathVariable Long id) {
        try {
            List<UploadedLab> uploadedLabs = lab_assignment_service.getUploadedLabsForLabAssignment(id);
            List<UploadedLabDTO> uploadedLabDTOs = uploadedLabs.stream()
                    .map(UploadedLabDTO::fromEntity)
                    .collect(Collectors.toList());

            return ResponseEntity.ok(uploadedLabDTOs);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping("/add-lab")
    public ResponseEntity<LabAssignmentDTO> addLabAssignment(@RequestBody LabAssignment lab_assignment, Long courseId) {

        System.out.println( "COURSE ID: " + courseId );

        LabAssignment newLabAssignment = lab_assignment_service.addLabAssignment(lab_assignment, courseId);
        LabAssignmentDTO labAssignmentDTO = LabAssignmentDTO.fromEntity( newLabAssignment);
        return new ResponseEntity<>(labAssignmentDTO, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<LabAssignmentDTO> updateLabAssignment(@RequestBody LabAssignment lab_assignment) {
        try {
            LabAssignment newLabAssignment = lab_assignment_service.updateLabAssignment(lab_assignment);
            LabAssignmentDTO newLabAssignmentDTO = LabAssignmentDTO.fromEntity( newLabAssignment);
            return new ResponseEntity<>(newLabAssignmentDTO, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLabAssignment(@PathVariable("id") Long id) {
        try {
            lab_assignment_service.deleteLabAssignment(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/{labId}/assign-section")
    public ResponseEntity<?> assignLabToSection(
            @RequestParam("sectionNo") Integer sectionNo,
            @RequestParam("courseId") Long courseId,
            @PathVariable("labId") Long labId
    ) {
        System.out.println( "SECTION NO: " + sectionNo + "COURSE ID: " + courseId + "LAB ID: " + labId );
        AssignmentRequest assignmentRequest = new AssignmentRequest();
        assignmentRequest.setSectionNo( sectionNo);
        assignmentRequest.setCourseId(courseId);
        // Fetch the section by courseId and sectionNo
        Section section = sectionService.findByCourseIdAndSectionNo(assignmentRequest.getCourseId(), assignmentRequest.getSectionNo());
        System.out.println( "SECTION ID: " + section.getId() );


        // Fetch the lab assignment by labId
        LabAssignment labAssignment = lab_assignment_service.findLabAssignmentById(labId);
        LabAssignmentDTO labAssignmentDTO = LabAssignmentDTO.fromEntity( labAssignment);

        // Assign the lab to the section
        section.getLabList().add(labAssignment);
        sectionService.addSection(section);

        return ResponseEntity.ok().build();
    }

    // Request body class for lab assignment request
    static class AssignmentRequest {
        private Long courseId;
        private Integer sectionNo;

        // Getters and setters

        public Long getCourseId() {
            return courseId;
        }

        public void setCourseId(Long courseId) {
            this.courseId = courseId;
        }

        public Integer getSectionNo() {
            return sectionNo;
        }

        public void setSectionNo(Integer sectionNo) {
            this.sectionNo = sectionNo;
        }
    }
}