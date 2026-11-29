package com.example.coded.controller;

import com.example.coded.model.LabAssignment;
import com.example.coded.service.PDFService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class PDFController {
    private final PDFService pdfService;

    @Autowired
    public PDFController(PDFService pdfService) {
        this.pdfService = pdfService;
    }

    @GetMapping("/parse-pdf")
    public String[] parsePDF(@RequestParam String filePath, @RequestParam LabAssignment labAssignment) {
        try {
            return pdfService.parsePDF(filePath, labAssignment);
        } catch (IOException e) {
            e.printStackTrace();
            return new String[]{"Error occurred while parsing PDF."};
        }
    }
}
