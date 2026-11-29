package com.example.coded.service;

import com.example.coded.dto.CodeAnalysisDTO;
import com.example.coded.dto.UploadedLabDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.CodeAnalysis;
import com.example.coded.model.Student;
import com.example.coded.model.UploadedLab;
import com.example.coded.model.User;
import com.example.coded.repository.CodeAnalysisRepository;
import com.example.coded.repository.UploadedLabRepository;
import com.example.coded.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CodeAnalysisService {


    private final CodeAnalysisRepository codeAnalysisRepository;
    private final UploadedLabRepository uploadedlabrepository;
    private final UserRepository userRepository;

    public CodeAnalysisService(CodeAnalysisRepository codeAnalysisRepository, UploadedLabRepository uploadedlabrepository, UserRepository userRepository) {
        this.codeAnalysisRepository = codeAnalysisRepository;
        this.uploadedlabrepository = uploadedlabrepository;
        this.userRepository = userRepository;
    }

    private CodeAnalysisDTO convertToDTO(CodeAnalysis codeAnalysis) {
        CodeAnalysisDTO dto = new CodeAnalysisDTO();
        dto.setS3FileKey(codeAnalysis.getS3FileKey());
        dto.setAnalysis_results(codeAnalysis.getAnalysis_results());
        dto.setUploadDate(codeAnalysis.getUploadDate());

        return dto;
    }

    /*
    public CodeAnalysisDTO getCodeAnalysisForStudent(Long labAssignmentId, Long studentId) {
        uploaded_lab_repository.findByLabAssignmentIdAndStudentId(labAssignmentId, studentId)
                .orElseThrow(() -> new RuntimeException("Uploadedlab is not not found for student with id " + studentId));

        CodeAnalysis codeAnalysis = uploaded_lab_repository.findByLabAssignmentIdAndStudentId(labAssignmentId, studentId).get().getCodeAnalysis();
        return convertToDTO(codeAnalysis);
    }*/



    public Student getStudent(Long id){
         Optional<User> student = userRepository.findByUserId(id);
        if (student.isPresent()) {
            User user = student.get();

            // Check if the user is a Student instance before casting
            if (user instanceof Student) {
                return (Student) user; // Safe to cast
            } else {
                throw new IllegalStateException("User with ID " + id + " is not a student");
            }
        } else {
            throw new IllegalStateException("No user found with ID " + id);
        }
    }

    public List<CodeAnalysis> getCodeAnalysisForStudent(Long studentId, Long labId) {
        //return codeAnalysisRepository.findCodeAnalysisByStudentIdAndLabId(studentId, labId)
                //.orElseThrow(() -> new NotFoundException("Code analysis with the given ID is not found."));
        return null;
    }

    public UploadedLab getUploadedLab(Long labId, Long studentId) {
        //UploadedLab uploadedLab = uploadedlabrepository.findByLabAssignmentIdAndStudentId(labId, studentId);
        //return uploadedlabrepository.findByLabAssignmentIdAndStudentId(labId, studentId);

        UploadedLab uploadedLab = uploadedlabrepository.findByLabAssignmentIdAndStudentId(labId, studentId)
                .orElseThrow(() -> new RuntimeException("UploadedLab not found for student with id " + studentId));
        return uploadedLab;
    }

    public CodeAnalysis addCodeAnalysis(CodeAnalysis codeAnalysis) {
        return codeAnalysisRepository.save(codeAnalysis);
        /*
        uploaded_lab_repository.findByLabAssignmentIdAndStudentId(labAssignmentId, studentId).get().setCodeAnalysis(codeAnalysis);
        return true;*/
    }

    public List<CodeAnalysis> listAllCodeAnalysis() {
        return codeAnalysisRepository.findAll();
    }

    public CodeAnalysis updateCodeAnalysis(CodeAnalysis codeAnalysis) {
        if (codeAnalysis.getId() == null) {
            throw new IllegalArgumentException("Updated codeAnalysis must have a valid ID.");
        }

        if (codeAnalysisRepository.existsById(codeAnalysis.getId())) {
            return codeAnalysisRepository.save(codeAnalysis);
        } else {
            throw new NotFoundException("codeAnalysis with ID " + codeAnalysis.getId() + " is not found.");
        }
        /*
        getCodeAnalysisForStudent(labAssignmentId, studentId);
        // Check if the stop exists in the database
        uploaded_lab_repository.findByLabAssignmentIdAndStudentId(labAssignmentId, studentId).get().setCodeAnalysis(codeAnalysis);
        return true;*/
    }

    public void deleteCodeAnalysis( Long id) {
        /*
        UploadedLab uploaded_lab_ = uploaded_lab_repository.findById(labAssignmentId)
                .orElseThrow(() -> new NotFoundException("UploadedLab with given id is not found"));*/
        CodeAnalysis codeAnalysis = codeAnalysisRepository.findById(id).orElseThrow(() -> new NotFoundException("Code analysis with the given ID is not found."));
        codeAnalysisRepository.delete(codeAnalysis);
    }


}
