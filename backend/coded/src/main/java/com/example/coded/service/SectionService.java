package com.example.coded.service;
import com.example.coded.model.Course;
import com.example.coded.model.Section;

import com.example.coded.exception.NotFoundException;
import com.example.coded.model.TA;
import com.example.coded.repository.CourseRepository;
import com.example.coded.repository.TARepository;
import com.example.coded.repository.UniversityRepository;
import com.example.coded.repository.SectionRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class SectionService {
    private final SectionRepository sectionRepository;
    //private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UniversityRepository universityRepository;
    private CourseRepository courseRepository;
    private TARepository taRepository;

    @Autowired
    public SectionService(SectionRepository sectionRepository,UniversityRepository universityRepository, CourseRepository courseRepository, TARepository taRepository) {
        this.sectionRepository = sectionRepository;
        this.universityRepository = universityRepository;
        this.courseRepository = courseRepository;
        this.taRepository = taRepository;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }
    public Section addSection(Section section){
        return sectionRepository.save(section);
    }

    public List<Section> addSectionsForCourse(Long courseId, int numberOfSections) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course with ID " + courseId + " not found"));

        List<Section> createdSections = new ArrayList<>();
        for (int i = 0; i < numberOfSections; i++) {
            Section section = new Section();
            // Set any required properties of the section, such as number, course, etc.
            section.setCourse(course); // Set the course for the section
            // Add any other necessary logic to initialize the section
            int secNum = i + 1;
            section.setNumber( secNum + "");
            section.setAddedBy( "Course Creation");

            createdSections.add( addSection(section));
        }

        return createdSections;
    }
    public Section findSectionByStudentIdAndCourseId(Long studentId, Long courseId) {
        // Fetch all sections for the given student ID
        List<Section> sections = sectionRepository.findByStudentId(studentId);

        // Filter out the section for the specific course ID
        Optional<Section> sectionOptional = sections.stream()
                .filter(section -> section.getCourse().getId().equals(courseId))
                .findFirst();

        return sectionOptional.orElse(null);
    }



    public List<Section> listAllSections(){
        return sectionRepository.findAll();
    }

    public Section updateSection(Section section){
        // Make sure the updatedStop object has a valid ID
        if (section.getId() == null) {
            throw new IllegalArgumentException("Updated section must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (sectionRepository.existsById(section.getId())) {
            return sectionRepository.save(section);
        } else {
            throw new NotFoundException("Section with ID " + section.getId() + " is not found.");
        }

    }
    public void deleteSection(Long id){
        Section section= sectionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Section with given id is not found"));

        sectionRepository.delete(section);
    }
    /*
    public List<SectionDTO> findSectionsByStudentId(Long studentId) {
        List<Section> sections = sectionRepository.findSectionsByStudentId(studentId);
        return sections.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    public Section findSectionById(Long id){
        return (Section) sectionRepository.findById(id).orElseThrow(() -> new NotFoundException("Section with given id is not found"));
    }*/
    public List<Course> findCoursesByStudentId(Long studentId) {
        List<Section> sections = sectionRepository.findByStudentId(studentId);
        // Assuming each Section has a getter for Course
        return sections.stream()
                .map(Section::getCourse)
                .distinct()
                .collect(Collectors.toList());
    }
    public List<Section> findSectionsByStudentId(Long studentId) {
        // Assuming SectionRepository has a method to find sections by studentId
        return sectionRepository.findSectionsByStudentId(studentId);
    }

    public void updateTASection( TA ta, Long sectionId) {
        Section section = sectionRepository.findById(sectionId)
                .orElseThrow(() -> new NotFoundException("Section not found with ID: " + sectionId));

        // Update TA-section relationship
        ta.getTaSectionList().add(section);

        // Get an instance of TARepository and save the updated TAs back to the database
        taRepository.save(ta);
    }

    public Section findByCourseIdAndSectionNo(Long courseId, Integer sectionNo) {
        return sectionRepository.findByCourseIdAndNumber(courseId, sectionNo.toString());
    }
}