package com.example.coded.controller;

import com.example.coded.dto.UploadedLabPartDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.UploadedLabPart;
import com.example.coded.service.UploadedLabPartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/uploadedLabPart")
public class UploadedLabPartController {
    private final UploadedLabPartService uploadedLabPartService;

    public UploadedLabPartController(UploadedLabPartService uploadedLabPartService) {
        this.uploadedLabPartService = uploadedLabPartService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UploadedLabPartDTO> getUploadedLabPartByID(@PathVariable("id") Long id) {
        try {
            UploadedLabPartDTO uploadedLabPartDTO = uploadedLabPartService.findUploadedLabPartById(id);
            return new ResponseEntity<>(uploadedLabPartDTO, HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<UploadedLabPartDTO> addUploadedLab(@RequestBody UploadedLabPart uploadedLabPart) {
        UploadedLabPart newUploadedLabPart = uploadedLabPartService.addUploadedLabPart(uploadedLabPart);
        return new ResponseEntity<>(UploadedLabPartDTO.fromEntity(newUploadedLabPart), HttpStatus.CREATED);
    }

    //    LIST OF UPLOADED LAB PARTS
    @PostMapping("/multipleParts")
    public ResponseEntity<List<UploadedLabPartDTO>> addAllUploadedLabParts(@RequestBody List<UploadedLabPart> uploadedLabPartList) {
        List<UploadedLabPart> uploadedLabParts = uploadedLabPartService.addAllUploadedLabParts(uploadedLabPartList);
        List<UploadedLabPartDTO> uploadedLabPartDTOS = new ArrayList<>();

        for (UploadedLabPart u : uploadedLabParts) {
            uploadedLabPartDTOS.add(UploadedLabPartDTO.fromEntity(u));
        }

        return new ResponseEntity<>(uploadedLabPartDTOS, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<UploadedLabPartDTO> updateUploadedLabPart(@RequestBody UploadedLabPart uploadedLabPart) {
        try {
            UploadedLabPart updated = uploadedLabPartService.updateUploadedLabPart(uploadedLabPart);
            return new ResponseEntity<>(UploadedLabPartDTO.fromEntity(updated), HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUploadedLab(@PathVariable("id") Long id) {
        try {
            uploadedLabPartService.deleteUploadedLabPart(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}

