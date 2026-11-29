package com.example.coded.controller;

import com.example.coded.exception.NotFoundException;
import com.example.coded.model.TA;
import com.example.coded.repository.TARepository;
import com.example.coded.service.SectionService;
import com.example.coded.model.Section;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/section")
public class SectionController {
    private final SectionService sectionService;
    private TARepository taRepository;

    public SectionController(SectionService sectionService, TARepository taRepository) {
        this.sectionService = sectionService;
        this.taRepository = taRepository;
    }
    @GetMapping
    public ResponseEntity<List<Section>> getAllSections(){
        List<Section> sections= sectionService.listAllSections();
        return new ResponseEntity<>(sections, HttpStatus.OK);
    }
    /*@GetMapping("/{id}")
    public ResponseEntity<Section> getSectionById(@PathVariable("id") Long id){
        try {
            Section section = sectionService.findSectionById(id);
            return new ResponseEntity<>(section, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<Section>(HttpStatus.BAD_REQUEST);
        }
    }*/

    @PostMapping
    public ResponseEntity<Section> addSection(@RequestBody Section section){

        Section newSection =sectionService.addSection(section);
        return new ResponseEntity<>(newSection, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Section> updateSection(@RequestBody Section section){
        try{
            Section newSection =sectionService.updateSection(section);
            return new ResponseEntity<>(newSection, HttpStatus.OK);
        }
        catch(NotFoundException ex){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSection(@PathVariable("id") Long id){
        try {
            sectionService.deleteSection(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/create")
    public ResponseEntity<List<Section>> createSections(@RequestBody SectionCreationRequest sectionCreationRequest) {
        List<Section> createdSections = sectionService.addSectionsForCourse(sectionCreationRequest.getCourseId(), sectionCreationRequest.getNumberOfSections());
        return new ResponseEntity<>(createdSections, HttpStatus.CREATED);
    }

    @PostMapping("/update-ta")
    public ResponseEntity<?> updateTASection(@RequestParam Long taId, @RequestParam Long sectionId) {
        try {
            System.out.println("INNNNN222");
            TA ta = taRepository.findById(taId)
                    .orElseThrow(() -> new NotFoundException("TA not found with ID: " + taId));

            sectionService.updateTASection(ta, sectionId);

            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }


    // Inner class to represent the request body for updating TA-section relationship
    public static class TASectionUpdateRequest {
        private TA ta;
        private Long sectionId;

        public TA getTA() {
            return ta;
        }

        public void setTA(TA ta) {
            this.ta = ta;
        }

        public Long getSectionId() {
            return sectionId;
        }

        public void setSectionId(Long sectionId) {
            this.sectionId = sectionId;
        }
    }

    public static class SectionCreationRequest {

        private Long courseId;
        private int numberOfSections;

        // Constructors, getters, and setters
        public SectionCreationRequest() {}

        public SectionCreationRequest(Long courseId, int numberOfSections) {
            this.courseId = courseId;
            this.numberOfSections = numberOfSections;
        }

        public Long getCourseId() {
            return courseId;
        }

        public void setCourseId(Long courseId) {
            this.courseId = courseId;
        }

        public int getNumberOfSections() {
            return numberOfSections;
        }

        public void setNumberOfSections(int numberOfSections) {
            this.numberOfSections = numberOfSections;
        }
    }

}

