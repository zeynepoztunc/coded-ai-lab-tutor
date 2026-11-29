package com.example.coded.service;

import java.io.File;
import java.io.IOException;

import com.example.coded.model.LabAssignment;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

@Service
public class PDFService {
    public String[] parsePDF(String filePath, LabAssignment labAssignment) throws IOException {
        // Load PDF document

        System.out.println( "IN THE FUNCTION: " + labAssignment.getObjective());
        PDDocument document = Loader.loadPDF( new File( filePath));

        // Create PDFTextStripper
        PDFTextStripper stripper = new PDFTextStripper();

        // Extract text from PDF
        String text = stripper.getText( document);

        // Split text into parts based on "Q1:", "Q2:", "Q3:"
        String[] parts = text.split("Q\\d+:"); // Split on Q1:, Q2:, Q3:

        // Close the document
        document.close();

        return parts;
    }
}
