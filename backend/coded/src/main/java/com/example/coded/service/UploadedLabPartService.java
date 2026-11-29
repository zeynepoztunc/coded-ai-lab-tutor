package com.example.coded.service;

import com.example.coded.dto.UploadedLabPartDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.UploadedLabPart;
import com.example.coded.repository.UploadedLabPartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UploadedLabPartService {
    private final UploadedLabPartRepository uploaded_lab_part_repository;

    @Autowired
    public UploadedLabPartService(UploadedLabPartRepository uploaded_lab_part_repository) {
        this.uploaded_lab_part_repository = uploaded_lab_part_repository;
    }

    public UploadedLabPartDTO findUploadedLabPartById(Long id) {
        Optional<UploadedLabPart> uploadedLabPart = uploaded_lab_part_repository.findById(id);
        return uploadedLabPart.map(UploadedLabPartDTO::fromEntity).orElse(null);
    }


    public UploadedLabPart addUploadedLabPart(UploadedLabPart uploadedLabPart) {
        return uploaded_lab_part_repository.save(uploadedLabPart);
    }

    public List<UploadedLabPart> addAllUploadedLabParts(List<UploadedLabPart> uploadedLabParts) {
        return uploaded_lab_part_repository.saveAll(uploadedLabParts);
    }

    public UploadedLabPart updateUploadedLabPart(UploadedLabPart uploadedLabPart) {
        if (uploadedLabPart.getId() == null) {
            throw new IllegalArgumentException("UploadedLabPart must have a valid ID.");
        }

        if (uploaded_lab_part_repository.existsById(uploadedLabPart.getId())) {
            return uploaded_lab_part_repository.save(uploadedLabPart);
        } else {
            throw new NotFoundException("UploadedLabPart with ID " + uploadedLabPart.getId() + " is not found.");
        }
    }

    public void deleteUploadedLabPart(Long id) {
        UploadedLabPart uploadedLabPart = uploaded_lab_part_repository.findById(id)
                .orElseThrow(() -> new NotFoundException("UploadedLabPart with given id is not found"));

        uploaded_lab_part_repository.delete(uploadedLabPart);
    }
}
