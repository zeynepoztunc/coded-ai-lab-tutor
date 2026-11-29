package com.example.coded.service;
import com.example.coded.dto.UniversityDTO;
import com.example.coded.model.Department;
import com.example.coded.model.University;
import com.example.coded.model.Instructor;
import com.example.coded.model.University;
import com.example.coded.dto.InstructorDto;
import com.example.coded.exception.NotFoundException;
import com.example.coded.repository.UniversityRepository;
import com.example.coded.repository.UniversityRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UniversityService {
    private final UniversityRepository universityRepository;

    @Autowired
    public UniversityService(UniversityRepository universityRepository) {
        this.universityRepository = universityRepository;
        //this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }
    public University addUniversity(University university){
        return universityRepository.save(university);
    }
    public List<University> listAllUniversities(){
        System.out.println("came to uni service");
        return universityRepository.findAll();
    }
    public List<UniversityDTO> getAllUniversities() {
        List<University> universities = universityRepository.findAll();
        return universities.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private UniversityDTO convertToDTO(University university) {
        List<String> departmentNames = university.getDepartments().stream()
                .map(department -> department.getName())
                .collect(Collectors.toList());
        return new UniversityDTO(university.getId(), university.getName(), departmentNames);
    }

    public University updateUniversity(University university){
        // Make sure the  object has a valid ID
        if (university.getId() == null) {
            throw new IllegalArgumentException("Updated university must have a valid ID.");
        }
        // Check if  exists in the database
        if (universityRepository.existsById((long) university.getId().intValue())) {
            return universityRepository.save(university);
        } else {
            throw new NotFoundException("University with ID " + university.getId() + " is not found.");
        }

    }
    public void deleteUniversity(int id){
        University university= universityRepository.findById((long) id)
                .orElseThrow(() -> new NotFoundException("University with given id is not found"));

        universityRepository.delete(university);
    }
    public University findUniversityById(int id){
        return (University) universityRepository.findById((long) id).orElseThrow(() -> new NotFoundException("University with given id is not found"));
    }

    public List<Department> findDepartmentsByUniversityId(Long universityId) {
        Optional<University> universityOptional = universityRepository.findById(universityId);
        return universityOptional.map(University::getDepartments).orElse(Collections.emptyList());
    }




}