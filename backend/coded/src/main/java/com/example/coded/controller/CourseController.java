package com.example.coded.controller;

import com.example.coded.dto.CourseDTO;
import com.example.coded.dto.LabAssignmentDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.*;
import com.example.coded.service.CourseService;
import com.example.coded.service.SectionService;
import com.example.coded.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;


@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/course")
public class CourseController {
    private final CourseService courseService;
    private final SectionService sectionService;
    private final UserService userService;


    public CourseController(CourseService courseService, SectionService sectionService, UserService userService) {

        this.courseService = courseService;
        this.sectionService = sectionService;

        this.userService = userService;
    }
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses(){
        List<Course> courses= courseService.listAllCourses();
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

   /* @GetMapping("/{courseId}/lab_assignments")
    public ResponseEntity<List<LabAssignment>> getLabAssignmentsByCourseId(@PathVariable Long courseId) {
        List<LabAssignment> labAssignments = courseService.findLabAssignmentsByCourseId(courseId);
        return ResponseEntity.ok(labAssignments);
    }*/

    @GetMapping("/{courseId}/lab_assignments")
    public ResponseEntity<List<LabAssignmentDTO>> getLabAssignmentsByCourseId(@PathVariable Long courseId) {
        List<LabAssignmentDTO> labAssignmentDTOs = courseService.findLabAssignmentsByCourseId(courseId);
        return ResponseEntity.ok(labAssignmentDTOs);
    }

    @GetMapping("/{courseId}/lab_assignment1")
    public ResponseEntity<List<LabAssignmentDTO>> getLabAssignmentsByCourseIdforSection1(@PathVariable Long courseId) {
        List<LabAssignmentDTO> labAssignmentDTOs = courseService.findLabAssignmentsByCourseIdForSectionOne(courseId);
        return ResponseEntity.ok(labAssignmentDTOs);
    }


    // New endpoint to fetch courses for a student
    @GetMapping("/student/{studentId}/courses")
    public ResponseEntity<List<CourseDTO>> getCoursesForStudent(@PathVariable Long studentId) {
        List<Section> sections = sectionService.findSectionsByStudentId(studentId);
        List<Course> courses = sections.stream()
                .map(Section::getCourse) // Assuming Section has a getCourse method
                .distinct() // To remove duplicates if a student is enrolled in multiple sections of the same course
                .collect(Collectors.toList());

        List<CourseDTO> courseDTOs = courses.stream()
                .map(CourseDTO::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(courseDTOs);
    }
    @GetMapping("/student/{userId}/course/{courseId}")
    public ResponseEntity<CourseDTO> getCourseAndSectionForStudent(@PathVariable Long userId, @PathVariable Long courseId) {
        // Fetch the section for the student and course
        Section section = sectionService.findSectionByStudentIdAndCourseId(userId, courseId);

        // If the student is not enrolled in the section for the course, return 404 Not Found
        if (section == null) {
            return ResponseEntity.notFound().build();
        }

        // Fetch the course for the section
        Course course = section.getCourse();

        // Create a CourseDTO object with the course details
        CourseDTO courseDTO = CourseDTO.fromEntity(course);
        // Set the section number for the course
        courseDTO.setSectionNumber(Integer.valueOf(section.getNumber()));

        return ResponseEntity.ok(courseDTO);
    }




    @GetMapping("/{courseId}/students/{studentId}/labs")
    public ResponseEntity<List<LabAssignmentDTO>> getLabsByCourseAndStudent(
            @PathVariable Long courseId, @PathVariable Long studentId) {

        try {
            List<LabAssignment> labs = courseService.findLabsByCourseAndStudent(courseId, studentId);
            // Convert each LabAssignment entity to LabAssignmentDTO
            List<LabAssignmentDTO> labDtos = labs.stream()
                    .map(LabAssignmentDTO::fromEntity) // Use static method from DTO
                    .collect(Collectors.toList());

            return ResponseEntity.ok(labDtos);
        } catch (Exception e) {
            // Handle exceptions, possibly returning a different HTTP status based on the exception type
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }



    /*   @GetMapping("/instructor/{id}")
    public ResponseEntity<List<Course>> getAllCoursesByInstructor(@PathVariable("id") Long id){
        try {
            List<Course> courses = courseService.findCoursesByInstructorId(id);
            if (courses.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(courses, HttpStatus.OK);
        } catch (NotFoundException ex) {
            System.out.println("problem when fetching courses");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }*/
     @GetMapping("/instructor/{id}")
     public ResponseEntity<List<CourseDTO>> getAllCoursesByInstructor(@PathVariable("id") Long id) {
         try {
             List<CourseDTO> courses = courseService.findCoursesByInstructorId(id);
             if (courses.isEmpty()) {
                 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
             }
             return new ResponseEntity<>(courses, HttpStatus.OK);
         } catch (NotFoundException ex) {
             System.out.println("Problem when fetching courses: " + ex.getMessage());
             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }
     }
  /*  @GetMapping("/student/{id}")
    public ResponseEntity<List<CourseDTO>> getAllCoursesOfStudent(@PathVariable("id") Long id) {
        try {
            List<CourseDTO> courses = courseService.findCoursesByStudentId(id);
            if (courses.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(courses, HttpStatus.OK);
        } catch (NotFoundException ex) {
            System.out.println("Problem when fetching courses: " + ex.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }*/

    /*@GetMapping("/student/{id}/sections")
    public ResponseEntity<List<SectionDTO>> getAllSectionsOfStudent(@PathVariable("id") Long id) {
        try {
            List<SectionDTO> sections = sectionService.findSectionsByStudentId(id);
            if (sections.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(sections, HttpStatus.OK);
        } catch (NotFoundException ex) {
            System.out.println("Problem when fetching sections: " + ex.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }*/

 /*   @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable("id") Long id){
        System.out.println("entered get course by id");
        try {
            Course course = courseService.findCourseById(id);
            return new ResponseEntity<>(course, HttpStatus.OK);
        } catch (NotFoundException ex) {
            System.out.println("course with id not found ");
            return new ResponseEntity<Course>(HttpStatus.NOT_FOUND);
        }
    }*/
     @GetMapping("/{id}")
     public ResponseEntity<CourseDTO> getCourseById(@PathVariable("id") Long id) {
         System.out.println("entered get course by id");
         try {
             CourseDTO courseDTO = courseService.findCourseById(id);
             return new ResponseEntity<>(courseDTO, HttpStatus.OK);
         } catch (NotFoundException ex) {
             System.out.println("course with id not found");
             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }
     }

    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course){

        Course newCourse =courseService.addCourse(course);
        return new ResponseEntity<>(newCourse, HttpStatus.CREATED);
    }

    @PostMapping("/create-users")
    public ResponseEntity<?> createUsers(@RequestParam Long courseId, @RequestParam String key) {
        return null;
        //send mail
    }

    @PutMapping
    public ResponseEntity<Course> updateCourse(@RequestBody Course course){
        try{
            Course newCourse =courseService.updateCourse(course);
            return new ResponseEntity<>(newCourse, HttpStatus.OK);
        }
        catch(NotFoundException ex){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable("id") Long id){
        try {
            courseService.deleteCourse(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{courseId}/num_sections")
    public ResponseEntity<Integer> getNumberOfSections(@PathVariable Long courseId) {
        try {
            int numberOfSections = courseService.getNumberOfSections(courseId);
            return ResponseEntity.ok(numberOfSections);
        } catch (NotFoundException ex) {
            return ResponseEntity.notFound().build();
        }
    }

}