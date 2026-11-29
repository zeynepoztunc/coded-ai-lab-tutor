package com.example.coded.service;
import com.example.coded.dto.CourseDTO;
import com.example.coded.dto.LabAssignmentDTO;
import com.example.coded.model.*;

import com.example.coded.dto.InstructorDto;
import com.example.coded.exception.NotFoundException;
import com.example.coded.repository.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final UniversityRepository universityRepository;
    private final InstructorRepository instructorRepository;

    private SectionRepository sectionRepository;
    private LabAssignmentRepository labAssignmentRepository;



    @Autowired
    public CourseService(CourseRepository courseRepository,UniversityRepository universityRepository,
                         InstructorRepository instructorRepository,
                         SectionRepository sectionRepository,LabAssignmentRepository labAssignmentRepository) {
        this.courseRepository = courseRepository;
        this.universityRepository = universityRepository;
        this.instructorRepository = instructorRepository;
        this.sectionRepository = sectionRepository;
        this.labAssignmentRepository =labAssignmentRepository ;
    }

    public List<LabAssignment> findLabsByCourseAndStudent(Long courseId, Long studentId) {
        List<Section> sections = sectionRepository.findByCourseId(courseId);
        System.out.println("Sections found for course ID " + courseId + ": " + sections);

        List<LabAssignment> studentLabs = new ArrayList<>();
        for (Section section : sections) {
            boolean studentEnrolled = section.getStudents().stream().anyMatch(student -> student.getId().equals(studentId));
            System.out.println("Checking if student ID " + studentId + " is enrolled in section " + section.getId() + ": " + studentEnrolled);

            if(studentEnrolled) {
                studentLabs.addAll(section.getLabList());
                System.out.println("Added labs from section " + section.getId() + ": " + section.getLabList());
            }
        }

        System.out.println("Total labs found for student ID " + studentId + " in course ID " + courseId + ": " + studentLabs);
        return studentLabs;
    }




  /*  public List<LabAssignment> findLabAssignmentsByCourseId(Long courseId) {
        // Fetch sections for the given course
        List<Section> sections = sectionRepository.findByCourseId(courseId);

        // Aggregate lab assignments from each section
        List<LabAssignment> labAssignments = new ArrayList<>();
        for (Section section : sections) {
            labAssignments.addAll(section.getLabList()); // Use the correct getter for your lab list in Section
        }

        return labAssignments;
    }*/

    public List<LabAssignmentDTO> findLabAssignmentsByCourseId(Long courseId) {
        List<Section> sections = sectionRepository.findByCourseId(courseId);

        List<LabAssignmentDTO> labAssignmentDTOs = new ArrayList<>();
        for (Section section : sections) {
            // Convert each LabAssignment to LabAssignmentDTO and add it to the list
            List<LabAssignmentDTO> dtos = section.getLabList().stream()
                    .map(LabAssignmentDTO::fromEntity)
                    .collect(Collectors.toList());
            labAssignmentDTOs.addAll(dtos);
        }

        return labAssignmentDTOs;
    }
    public List<LabAssignmentDTO> findLabAssignmentsByCourseIdForSectionOne(Long courseId) {
        List<Section> sections = sectionRepository.findByCourseId(courseId);

        List<LabAssignmentDTO> labAssignmentDTOs = new ArrayList<>();
        for (Section section : sections) {
            // Check if the section number is 1
            if (section.getNumber().equals("1")) {
                List<LabAssignmentDTO> dtos = section.getLabList().stream()
                        .map(LabAssignmentDTO::fromEntity)
                        .collect(Collectors.toList());
                labAssignmentDTOs.addAll(dtos);
            }
        }

        return labAssignmentDTOs;
    }



    public Course addCourse(Course course) {
        // Fetch the University entity corresponding to the ID 1
        University university = universityRepository.findById(1L).orElse(null); // Assuming 1 is the ID of the university

        if (university == null) {
            // Handle the case where the university with ID 1 does not exist
            throw new RuntimeException("University with ID 1 not found");
        }

        // Set the fetched university to the course object
        course.setUniversity(university);

        // Save the course
        Course newCourse = courseRepository.save(course);

        // Update the instructor_course table
        List<Instructor> instructors = course.getInstructors();
        if (instructors != null && !instructors.isEmpty()) {
            for (Instructor instructor : instructors) {
                // Retrieve instructor from database
                Instructor existingInstructor = instructorRepository.findById(instructor.getId()).orElse(null);
                if (existingInstructor != null) {
                    // Add the course to the instructor's courseList
                    existingInstructor.getCourseList().add(newCourse);
                    instructorRepository.save(existingInstructor);
                }
            }
        }

        return newCourse;
    }


    public List<Course> listAllCourses(){
        return courseRepository.findAll();
    }


    public Course updateCourse(Course course){
        // Make sure the updatedStop object has a valid ID
        if (course.getId() == null) {
            throw new IllegalArgumentException("Updated course must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (courseRepository.existsById(course.getId())) {
            return courseRepository.save(course);
        } else {
            throw new NotFoundException("Course with ID " + course.getId() + " is not found.");
        }

    }
    public void deleteCourse(Long id){
        Course course= courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Course with given id is not found"));

        courseRepository.delete(course);
    }
    /*public Course findCourseById(Long id){
        return (Course) courseRepository.findById(id).orElseThrow(() -> new NotFoundException("Course with given id is not found"));
    }*/
    public CourseDTO findCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Course with given id is not found"));
        return CourseDTO.fromEntity(course);
    }


    /*  public List<Course> findCoursesByInstructorId(Long instructor_id) {
        List<Course> courses = courseRepository.findByInstructorId(instructor_id);
        System.out.println("in the course service");

        if (courses.isEmpty()) {
            throw new NotFoundException("No courses found for instructor with ID: " + instructor_id);
        }
        return courses;
    }*/
      public List<CourseDTO> findCoursesByInstructorId(Long instructorId) {
          List<Course> courses = courseRepository.findByInstructorId(instructorId);
          if (courses.isEmpty()) {
              throw new NotFoundException("No courses found for instructor with ID: " + instructorId);
          }
          return courses.stream().map(CourseDTO::fromEntity).collect(Collectors.toList());
      }

    public int getNumberOfSections(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found with ID: " + courseId));
        return course.getNoOfSections();
    }


   /* public List<CourseDTO> findCoursesByStudentId(Long instructorId) {
        List<Course> courses = courseRepository.findByStudentId(instructorId);
        if (courses.isEmpty()) {
            throw new NotFoundException("No courses found for instructor with ID: " + instructorId);
        }
        return courses.stream().map(CourseDTO::fromEntity).collect(Collectors.toList());
    }*/


   /* @Transactional
    public void addInstructorToCourse(Long courseId, Long instructorId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found!"));
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor not found!"));

        course.getInstructors().add(instructor);
        // You can also add the course to the instructor's list if needed for bi-directional relationship
        instructor.getCourseList().add(course);

        courseRepository.save(course);
    }
*/

}