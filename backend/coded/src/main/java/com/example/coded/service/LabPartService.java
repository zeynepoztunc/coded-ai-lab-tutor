package com.example.coded.service;

import com.example.coded.exception.NotFoundException;
import com.example.coded.model.LabPart;
import com.example.coded.repository.LabPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LabPartService {
    private final LabPartRepository lab_part_repository;


    @Autowired
    public LabPartService(LabPartRepository lab_part_repository) {
        this.lab_part_repository = lab_part_repository;
    }

    public LabPart addLabPart(LabPart lab_part) {
        return lab_part_repository.save(lab_part);
    }

    public List<LabPart> listAllLabParts() {
        return lab_part_repository.findAll();
    }

    public LabPart findLabPartById(Long id) {
        return (LabPart) lab_part_repository.findById(id).orElseThrow(() -> new NotFoundException("LabPart with given id is not found"));
    }

    public Optional<List<LabPart>> findLabPartsByLabAssignmentId(Long id) {
        return lab_part_repository.findByLabAssignmentId(id);
    }

    public LabPart updateLabPart(LabPart lab_part) {
        // Make sure the updatedStop object has a valid ID
        if (lab_part.getId() == null) {
            throw new IllegalArgumentException("Updated lab_part must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (lab_part_repository.existsById(lab_part.getId())) {
            return lab_part_repository.save(lab_part);
        } else {
            throw new NotFoundException("LabPart with ID " + lab_part.getId() + " is not found.");
        }
    }

    public void deleteLabPart(Long id) {
        LabPart lab_part = lab_part_repository.findById(id)
                .orElseThrow(() -> new NotFoundException("LabPart with given id is not found"));

        lab_part_repository.delete(lab_part);
    }
}
