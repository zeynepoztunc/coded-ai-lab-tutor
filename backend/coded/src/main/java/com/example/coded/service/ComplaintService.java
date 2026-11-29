package com.example.coded.service;
import com.example.coded.model.Complaint;
import com.example.coded.model.Instructor;
import com.example.coded.model.University;
import com.example.coded.dto.InstructorDto;
import com.example.coded.exception.NotFoundException;
import com.example.coded.repository.UniversityRepository;
import com.example.coded.repository.ComplaintRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class ComplaintService {
    private final ComplaintRepository complaintRepository;
    //private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UniversityRepository universityRepository;

    @Autowired
    public ComplaintService(ComplaintRepository complaintRepository,UniversityRepository universityRepository) {
        this.complaintRepository = complaintRepository;
        this.universityRepository = universityRepository;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }
    public Complaint addComplaint(Complaint complaint){
        return complaintRepository.save(complaint);
    }
    public List<Complaint> listAllComplaints(){
        return complaintRepository.findAll();
    }

    public Complaint updateComplaint(Complaint complaint){
        // Make sure the updatedStop object has a valid ID
        if (complaint.getId() == null) {
            throw new IllegalArgumentException("Updated complaint must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (complaintRepository.existsById(complaint.getId())) {
            return complaintRepository.save(complaint);
        } else {
            throw new NotFoundException("Complaint with ID " + complaint.getId() + " is not found.");
        }
    }
    public void deleteComplaint(Long id){
        Complaint complaint= complaintRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Complaint with given id is not found"));

        complaintRepository.delete(complaint);
    }
    public Complaint findComplaintById(Long id){
        return (Complaint) complaintRepository.findById(id).orElseThrow(() -> new NotFoundException("Complaint with given id is not found"));
    }

}