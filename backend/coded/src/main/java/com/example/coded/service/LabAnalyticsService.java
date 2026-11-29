package com.example.coded.service;
import com.example.coded.model.LabAnalytics;
import com.example.coded.model.Instructor;
import com.example.coded.model.University;
import com.example.coded.dto.InstructorDto;
import com.example.coded.exception.NotFoundException;
import com.example.coded.repository.UniversityRepository;
import com.example.coded.repository.LabAnalyticsRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class LabAnalyticsService {
    private final LabAnalyticsRepository lab_analytics_repository;
    //private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final UniversityRepository universityRepository;

    @Autowired
    public LabAnalyticsService(LabAnalyticsRepository lab_analytics_repository,UniversityRepository universityRepository) {
        this.lab_analytics_repository = lab_analytics_repository;
        this.universityRepository = universityRepository;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }
    public LabAnalytics addLabAnalytics(LabAnalytics lab_analytics){
        return lab_analytics_repository.save(lab_analytics);
    }
    public List<LabAnalytics> listAllLabAnalyticss(){
        return lab_analytics_repository.findAll();
    }

    public LabAnalytics updateLabAnalytics(LabAnalytics lab_analytics){
        // Make sure the updatedStop object has a valid ID
        if (lab_analytics.getId() == null) {
            throw new IllegalArgumentException("Updated lab_analytics must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (lab_analytics_repository.existsById(lab_analytics.getId())) {
            return lab_analytics_repository.save(lab_analytics);
        } else {
            throw new NotFoundException("LabAnalytics with ID " + lab_analytics.getId() + " is not found.");
        }

    }
    public void deleteLabAnalytics(Long id){
        LabAnalytics lab_analytics= lab_analytics_repository.findById(id)
                .orElseThrow(() -> new NotFoundException("LabAnalytics with given id is not found"));

        lab_analytics_repository.delete(lab_analytics);
    }
    public LabAnalytics findLabAnalyticsById(Long id){
        return (LabAnalytics) lab_analytics_repository.findById(id).orElseThrow(() -> new NotFoundException("LabAnalytics with given id is not found"));
    }

}