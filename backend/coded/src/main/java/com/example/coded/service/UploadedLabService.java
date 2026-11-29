package com.example.coded.service;

import com.example.coded.dto.GradingDto;
import com.example.coded.dto.UploadedLabDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.UploadedLab;
import com.example.coded.model.User;
import com.example.coded.repository.*;
import com.example.coded.repository.UploadedLabRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class UploadedLabService {
    private final UploadedLabRepository uploaded_lab_repository;
    private final UniversityRepository universityRepository;
    private final UserRepository user_repository;


    @Autowired
    public UploadedLabService(UploadedLabRepository uploaded_lab_repository, UniversityRepository universityRepository, UserRepository userRepository) {
        this.uploaded_lab_repository = uploaded_lab_repository;
        this.universityRepository = universityRepository;
        user_repository = userRepository;
    }

    public UploadedLabDTO getUploadedLabForStudent(Long labAssignmentId, Long studentId) {
        UploadedLab uploadedLab = uploaded_lab_repository.findByLabAssignmentIdAndStudentId(labAssignmentId, studentId)
                .orElseThrow(() -> new RuntimeException("UploadedLab not found for student with id " + studentId));
        return UploadedLabDTO.fromEntity(uploadedLab);
    }

    public List<UploadedLabDTO> findAllUploadedLabsFromLabId(Long labAssignmentId) {
        Optional<List<UploadedLab>> uploadedLabs = uploaded_lab_repository.findUploadedLabByLabAssignmentId(labAssignmentId);
        List<UploadedLabDTO> uploadedLabDTOS = new ArrayList<>();

        uploadedLabs.ifPresent(labs -> {
            for (UploadedLab u : labs) {
                uploadedLabDTOS.add(UploadedLabDTO.fromEntity(u));
            }
        });
        return uploadedLabDTOS;
    }

    public UploadedLab addUploadedLab(UploadedLab uploaded_lab_) {
        return uploaded_lab_repository.save(uploaded_lab_);
    }

    public List<UploadedLab> listAllUploadedLabs() {
        return uploaded_lab_repository.findAll();
    }

  /*  public UploadedLab updateUploadedLab(UploadedLab uploaded_lab_) {
        // Make sure the updatedStop object has a valid ID
        if (uploaded_lab_.getId() == null) {
            throw new IllegalArgumentException("Updated uploaded_lab_ must have a valid ID.");
        }
        // Check if the stop exists in the database
        if (uploaded_lab_repository.existsById(uploaded_lab_.getId())) {
            return uploaded_lab_repository.save(uploaded_lab_);
        } else {
            throw new NotFoundException("UploadedLab with ID " + uploaded_lab_.getId() + " is not found.");
        }

    }*/
  public UploadedLab updateUploadedLab(GradingDto gradingDTO) {
      // Retrieve UploadedLab entity from the database based on gradingDTO id
      UploadedLab uploadedLab = uploaded_lab_repository.findById(gradingDTO.getId())
              .orElseThrow(() -> new NotFoundException("UploadedLab not found"));

      // Update the entity with grade and feedback from the DTO
      uploadedLab.setGrade(gradingDTO.getGrade());
      uploadedLab.setFeedback(gradingDTO.getFeedback());
      if(uploadedLab.getGrade()!=-1){
          uploadedLab.set_graded(true);
      }
      uploadedLab.setGraded_on(LocalDateTime.now());
      User user = user_repository.findById(gradingDTO.getGraded_by_id())
              .orElseThrow(() -> new NotFoundException("Grader not found"));

      uploadedLab.setGraded_by(user);

      // Save the updated entity
      return uploaded_lab_repository.save(uploadedLab);
  }




    public void deleteUploadedLab(Long id) {
        UploadedLab uploaded_lab_ = uploaded_lab_repository.findById(id)
                .orElseThrow(() -> new NotFoundException("UploadedLab with given id is not found"));

        uploaded_lab_repository.delete(uploaded_lab_);
    }

    public UploadedLab findUploadedLabById(Long id) {
        return (UploadedLab) uploaded_lab_repository.findById(id).orElseThrow(() -> new NotFoundException("UploadedLab with given id is not found"));
    }

}