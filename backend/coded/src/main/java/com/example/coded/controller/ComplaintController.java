package com.example.coded.controller;

import com.example.coded.exception.NotFoundException;
import com.example.coded.service.ComplaintService;
import com.example.coded.model.Complaint;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/complaint")
public class ComplaintController {
    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }
    @GetMapping
    public ResponseEntity<List<Complaint>> getAllComplaints(){
        List<Complaint> complaints= complaintService.listAllComplaints();
        return new ResponseEntity<>(complaints, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Complaint> getComplaintById(@PathVariable("id") Long id){
        try {
            Complaint complaint = complaintService.findComplaintById(id);
            return new ResponseEntity<>(complaint, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<Complaint>(HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping
    public ResponseEntity<Complaint> addComplaint(@RequestBody Complaint complaint){

        Complaint newComplaint =complaintService.addComplaint(complaint);
        return new ResponseEntity<>(newComplaint, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Complaint> updateComplaint(@RequestBody Complaint complaint){
        try{
            Complaint newComplaint =complaintService.updateComplaint(complaint);
            return new ResponseEntity<>(newComplaint, HttpStatus.OK);
        }
        catch(NotFoundException ex){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteComplaint(@PathVariable("id") Long id){
        try {
            complaintService.deleteComplaint(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}