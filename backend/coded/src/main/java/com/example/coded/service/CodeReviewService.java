package com.example.coded.service;

import com.example.coded.dto.CodeReviewDTO;
import com.example.coded.dto.UploadedLabDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.CodeReview;
import com.example.coded.model.UploadedLab;
import com.example.coded.model.User;
import com.example.coded.repository.CodeReviewRepository;
import com.example.coded.repository.UploadedLabRepository;
import com.example.coded.repository.UserRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CodeReviewService {

    private final CodeReviewRepository codeReviewRepository;
    private final UploadedLabRepository uploadedlabrepository;
    private final UserRepository userRepository;


    public CodeReviewService(CodeReviewRepository codeReviewRepository, UploadedLabRepository uploadedlabrepository, UserRepository userRepository) {
        this.codeReviewRepository = codeReviewRepository;
        this.uploadedlabrepository = uploadedlabrepository;
        this.userRepository = userRepository;
    }
/*
    private CodeReviewDTO convertToDTO(CodeReview codeReview) {
        CodeReviewDTO dto = new CodeReviewDTO();

        dto.setComment(codeReview.getComment());
        dto.setCodeFileKey(codeReview.getCodeFileKey());
        dto.setLineOfCode(codeReview.getLineOfCode());

        dto.setCommentedOn(codeReview.getCommentedOn());
        dto.setWhoCommented(codeReview.getWhoCommented());
        return dto;
    }*/

    @Transactional
    public List<CodeReviewDTO> getCodeReviewsForStudent(Long commentedOn, Long whoCommented, String fileKey) {

        User student = userRepository.getById(commentedOn);
        User instructor = userRepository.getById(whoCommented);
        System.out.println("The student"+ student.getFullName());
        System.out.println("The instructor" +  instructor.getFullName());

        Optional<List<CodeReview>>  codeReviews = codeReviewRepository.findByCommentedOnWhoCommentedFileKey(student, instructor,fileKey);

        List<CodeReviewDTO> codeReviewDTO = new ArrayList<>();

        codeReviews.ifPresent(review -> {
            for (CodeReview u : review) {
                codeReviewDTO.add(CodeReviewDTO.fromEntity(u));
            }
        });
        return codeReviewDTO;


    }

    public CodeReview addCodeReview(CodeReview codeReview) {
        return codeReviewRepository.save(codeReview);
    }

    public UploadedLab getUploadedLabById(Long labId, Long studentId){
        //Optional<UploadedLab> optionalUploadedLab = uploadedlabrepository.findByLabAssignmentIdAndStudentId(labId, studentId);
        Optional<UploadedLab> optionalUploadedLab = uploadedlabrepository.findById(labId);

        if (optionalUploadedLab.isPresent()) {
            System.out.println("Found the uploaded lab");

            return optionalUploadedLab.get();
        } else {
            System.out.println("inside null");
            return null;
        }

    }

    public List<CodeReview> listAllCodeReviews() {
        return codeReviewRepository.findAll();
    }

    public CodeReview updateCodeReview(CodeReview codeReview) {
        if (codeReview.getId() == null) {
            throw new IllegalArgumentException("Updated codeAnalysis must have a valid ID.");
        }

        if (codeReviewRepository.existsById(codeReview.getId())) {
            return codeReviewRepository.save(codeReview);
        } else {
            throw new NotFoundException("codeReview with ID " + codeReview.getId() + " is not found.");
        }
    }

    public void deleteCodeReview( Long id) {
        CodeReview codeReview = codeReviewRepository.findById(id).orElseThrow(() -> new NotFoundException("Code review with the given ID is not found."));
        codeReviewRepository.delete(codeReview);
    }

    public void deleteCodeReviewByInfo( Long lineOfCode,  Long commentedOn, Long whoCommented, String codeFileKey) throws IOException {
        User student = userRepository.getById(commentedOn);
        User instructor = userRepository.getById(whoCommented);

        CodeReview codeReview = codeReviewRepository.findByCommentedOnWhoCommentedLineOfCodeFileKey(student, instructor, lineOfCode,codeFileKey);
        codeReviewRepository.delete(codeReview);
    }

    public User getUser(Long id) {
        User newUser = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User with the given ID is not found."));
        return newUser;
    }

}
