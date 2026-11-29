package com.example.coded.service;

import com.example.coded.dto.FileDTO;
import com.example.coded.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.Optional;

import com.example.coded.model.File;

@Service
public class FileService {

    @Autowired
    private FileRepository fileRepository;
    public void saveFile(MultipartFile file) throws IOException {
        // Create a FileEntity object
        File fileEntity = new File();
        fileEntity.setFilename(file.getOriginalFilename());
        fileEntity.setContent(file.getBytes());
        fileEntity.setSize(file.getSize());

        // Save the file entity to the database
        fileRepository.save(fileEntity);
    }
    public Optional<FileDTO> getFileMetadata(Long fileId) {
        return fileRepository.findFileDTOById(fileId);
    }
}

