package com.example.coded.controller;

import com.example.coded.dto.FileDTO;
import com.example.coded.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/file")
@RestController
public class FileController {
    @Autowired
    private FileService fileService;

    @PostMapping("/upload-file")
    public String uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // Save the file to the database
            fileService.saveFile(file);
            return "File uploaded successfully";
        } catch (IOException e) {
            e.printStackTrace();
            return "Error uploading file";
        }
    }
    @GetMapping("/{id}/metadata")
    public ResponseEntity<FileDTO> getFileMetadata(@PathVariable Long id) {
        return fileService.getFileMetadata(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

