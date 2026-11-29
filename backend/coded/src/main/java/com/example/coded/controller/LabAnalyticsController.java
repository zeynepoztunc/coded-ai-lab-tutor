package com.example.coded.controller;

import com.example.coded.exception.NotFoundException;
import com.example.coded.service.LabAnalyticsService;
import com.example.coded.model.LabAnalytics;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/lab_analytics")
public class LabAnalyticsController {
    private final LabAnalyticsService lab_analytics_service;

    public LabAnalyticsController(LabAnalyticsService lab_analytics_service) {
        this.lab_analytics_service = lab_analytics_service;
    }
    @GetMapping
    public ResponseEntity<List<LabAnalytics>> getAllLabAnalyticss(){
        List<LabAnalytics> lab_analyticss= lab_analytics_service.listAllLabAnalyticss();
        return new ResponseEntity<>(lab_analyticss, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<LabAnalytics> getLabAnalyticsById(@PathVariable("id") Long id){
        try {
            LabAnalytics lab_analytics = lab_analytics_service.findLabAnalyticsById(id);
            return new ResponseEntity<>(lab_analytics, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<LabAnalytics>(HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping
    public ResponseEntity<LabAnalytics> addLabAnalytics(@RequestBody LabAnalytics lab_analytics){

        LabAnalytics newLabAnalytics =lab_analytics_service.addLabAnalytics(lab_analytics);
        return new ResponseEntity<>(newLabAnalytics, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<LabAnalytics> updateLabAnalytics(@RequestBody LabAnalytics lab_analytics){
        try{
            LabAnalytics newLabAnalytics =lab_analytics_service.updateLabAnalytics(lab_analytics);
            return new ResponseEntity<>(newLabAnalytics, HttpStatus.OK);
        }
        catch(NotFoundException ex){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLabAnalytics(@PathVariable("id") Long id){
        try {
            lab_analytics_service.deleteLabAnalytics(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}