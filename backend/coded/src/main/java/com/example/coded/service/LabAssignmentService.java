package com.example.coded.service;

import com.example.coded.exception.NotFoundException;
import com.example.coded.model.LabAssignment;
import com.example.coded.model.Section;
import com.example.coded.model.UploadedLab;
import com.example.coded.repository.LabAssignmentRepository;
import com.example.coded.repository.SectionRepository;
import com.example.coded.repository.UniversityRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LabAssignmentService {
    private final LabAssignmentRepository lab_assignment_repository;
    private final UniversityRepository universityRepository;
    private final SectionRepository sectionRepository;

    @Autowired
    public LabAssignmentService(LabAssignmentRepository lab_assignment_repository, UniversityRepository universityRepository, SectionRepository sectionRepository) {
        this.lab_assignment_repository = lab_assignment_repository;
        this.universityRepository = universityRepository;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.sectionRepository = sectionRepository;
    }
    public List<UploadedLab> getUploadedLabsForLabAssignment(Long labAssignmentId) {
        LabAssignment labAssignment = lab_assignment_repository.findByIdWithUploadedLabs(labAssignmentId)
                .orElseThrow(() -> new EntityNotFoundException("Lab Assignment not found for id " + labAssignmentId));
        return new ArrayList<>(labAssignment.getUploadedLabs());
    }
    public LabAssignment getLabAssignmentWithUploadedLabs(Long id) {
        return lab_assignment_repository.findByIdWithUploadedLabs(id)
                .orElseThrow(() -> new EntityNotFoundException("Lab Assignment not found for id " + id));
    }

    //public List<LabAssignment> findLabsByCourseId(Long courseId) {
        // Assuming you have a method in your repository to fetch labs by course ID
    //    return lab_assignment_repository.findByCourseId(courseId);
    //}


    public LabAssignment addLabAssignment(LabAssignment lab_assignment, Long courseId) {
        return lab_assignment_repository.save(lab_assignment);
    }

    public LabAssignment addLabAssignmentToSection(LabAssignment labAssignment, Long sectionId) {
        //find the section to which you want to add the lab assignment
        Section section = sectionRepository.findById(sectionId)
                .orElseThrow(() -> new RuntimeException("Section not found with ID: " + sectionId));

        // add the lab assignment to the section
        section.getLabList().add(labAssignment);

        // Also set the section in the lab assignment if needed
        // Assuming there's a method in LabAssignment to set the sections
        labAssignment.getSections().add(section);

        // save the lab assignment which should cascade and update the join table if cascade is set up
        lab_assignment_repository.save(labAssignment);

        // Save the section to update the relationship in the join table
        sectionRepository.save(section);

        return labAssignment;
    }


    public List<LabAssignment> listAllLabAssignments() {
        return lab_assignment_repository.findAll();
    }

    public LabAssignment updateLabAssignment(LabAssignment lab_assignment) {
        // Make sure the updatedStop object has a valid ID
        if (lab_assignment.getId() == null) {
            throw new IllegalArgumentException("Updated lab_assignment must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (lab_assignment_repository.existsById(lab_assignment.getId())) {
            return lab_assignment_repository.save(lab_assignment);
        } else {
            throw new NotFoundException("LabAssignment with ID " + lab_assignment.getId() + " is not found.");
        }

    }

    public void deleteLabAssignment(Long id) {
        LabAssignment lab_assignment = lab_assignment_repository.findById(id)
                .orElseThrow(() -> new NotFoundException("LabAssignment with given id is not found"));

        lab_assignment_repository.delete(lab_assignment);
    }

    public LabAssignment findLabAssignmentById(Long id) {
        return (LabAssignment) lab_assignment_repository.findById(id).orElseThrow(() -> new NotFoundException("LabAssignment with given id is not found"));
    }

}