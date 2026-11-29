package com.example.coded.controller;

import com.example.coded.dto.LabPartDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.LabPart;
import com.example.coded.service.LabPartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/lab_part")
public class LabPartController {
    private final LabPartService lab_part_service;

    public LabPartController(LabPartService lab_part_service) {
        this.lab_part_service = lab_part_service;
    }

    @GetMapping("/by_lab_id/{id}")
    public ResponseEntity<Optional<List<LabPartDTO>>> getAllLabPartsForLabAssignment(@PathVariable("id") Long id) {
        try {
            Optional<List<LabPart>> lab_parts = lab_part_service.findLabPartsByLabAssignmentId(id);
            Optional<List<LabPartDTO>> labPartDTOS = Optional.of(new ArrayList<>());

            lab_parts.ifPresent(parts -> {
                parts.forEach(part -> {
                    LabPartDTO labPartDTO = LabPartDTO.fromEntity(part);
                    labPartDTOS.get().add(labPartDTO);
                });
            });

            return new ResponseEntity<>(labPartDTOS, HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<Optional<List<LabPartDTO>>>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<LabPartDTO> getLabPartById(@PathVariable("id") Long id) {
        try {
            LabPart lab_part = lab_part_service.findLabPartById(id);
            LabPartDTO lab_part_DTO = LabPartDTO.fromEntity(lab_part);
            return new ResponseEntity<>(lab_part_DTO, HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<LabPartDTO>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping
    public ResponseEntity<LabPartDTO> addLabPart(@RequestBody LabPart lab_part) {
        LabPart newLabPart = lab_part_service.addLabPart(lab_part);
        LabPartDTO labPartDTO = LabPartDTO.fromEntity(newLabPart);
        return new ResponseEntity<>(labPartDTO, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<LabPartDTO> updateLabPart(@RequestBody LabPart lab_part) {
        try {
            LabPart updated_lab_part = lab_part_service.updateLabPart(lab_part);
            LabPartDTO labPartDTO = LabPartDTO.fromEntity(updated_lab_part);
            return new ResponseEntity<>(labPartDTO, HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<LabPartDTO>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLabPart(@PathVariable("id") Long id) {
        try {
            lab_part_service.deleteLabPart(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

}
