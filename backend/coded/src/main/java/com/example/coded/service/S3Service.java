package com.example.coded.service;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.LabAssignment;
import com.example.coded.model.LabPart;
import com.example.coded.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import java.io.ByteArrayInputStream;
import java.util.List;

import org.apache.pdfbox.Loader;


@Service
public class S3Service {

    private final LabAssignmentRepository labAssignmentRepository;
    private final LabPartRepository labPartRepository;
    @Autowired
    private UploadedLabPartRepository uploadedLabPartRepository;

    public S3Service( LabAssignmentRepository labAssignmentRepository, LabPartRepository labPartRepository) {
        this.labAssignmentRepository = labAssignmentRepository;
        this.labPartRepository =  labPartRepository;
    }

    @Autowired
    private AmazonS3 amazonS3;

    public void uploadFile(String bucketName, String key, MultipartFile file) throws IOException {
        File convertedFile = convertMultiPartToFile(file);
        amazonS3.putObject(new PutObjectRequest(bucketName, key, convertedFile));
        convertedFile.delete(); // Delete the temporary file
    }

    public void uploadFileContent(String bucketName, String key, String content) {
        byte[] fileContent = content.getBytes();
        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentLength(fileContent.length);
        ByteArrayInputStream inputStream = new ByteArrayInputStream(fileContent);
        amazonS3.putObject(new PutObjectRequest(bucketName, key, inputStream, metadata));

        System.out.println( "FILE UPLOADED");
    }

    // Utility method to convert MultipartFile to File
    private File convertMultiPartToFile(MultipartFile file) throws IOException {
        File convFile = new File(file.getOriginalFilename());
        file.transferTo(convFile);
        return convFile;
    }

    public ArrayList<String> parsePDF(byte[] content, Long labAssignmentId) throws IOException {
        ArrayList<String> questions = new ArrayList<>();

        PDDocument document = Loader.loadPDF(content);

        PDFTextStripper stripper = new PDFTextStripper();
        String text = stripper.getText(document);
        String[] parts = text.split("Q\\d+:"); // Split on Q1:, Q2:, Q3:

        int numParts = parts.length;

        // Store questions and sample runs for each part
        List<QuestionAndSampleRuns> questionAndSampleRunsList = new ArrayList<>();

        // Iterate over parts
        for (int i = 1; i < parts.length; i++) { // Start from index 1 to skip initial empty part
            String[] questionAndRuns = parts[i].split("Sample Run \\d+:"); // Split on Sample Run 1:, Sample Run 2:...
            String question = questionAndRuns[0].trim();
            List<String> sampleRuns = new ArrayList<>();
            // Add sample runs to the list
            for (int j = 1; j < questionAndRuns.length; j++) {
                sampleRuns.add(questionAndRuns[j].trim());
            }
            // Add question and sample runs to the list
            questionAndSampleRunsList.add(new QuestionAndSampleRuns(question, sampleRuns));
        }

        LabAssignment labAssignment = labAssignmentRepository.findById(labAssignmentId)
                .orElseThrow(() -> new NotFoundException("LabAssignment not found with id: " + labAssignmentId));

        labAssignment.setNoOfParts(numParts);

        // Store questions in an ArrayList
        for (int i = 1; i < parts.length; i++) { // Start from index 1 to skip initial empty part
            String question = parts[i].trim();
            questions.add(question);

            LabPart labPart = new LabPart();
            labPart.setLabAssignment(labAssignment);
            labPart.setPartNo("" + i);
            labPart.setAddedBy("Pdf Parser");
            labPart.setQuestion(question);

            // Find the corresponding QuestionAndSampleRuns object
            QuestionAndSampleRuns qs = questionAndSampleRunsList.get(i - 1);

            // Set the example_io field of the lab part to the sample runs
            labPart.setExampleIO(String.join("\n", qs.getSampleRuns()));

            labPartRepository.save(labPart);
        }

        return questions;
    }


    static class QuestionAndSampleRuns {
        private final String question;
        private final List<String> sampleRuns;

        public QuestionAndSampleRuns(String question, List<String> sampleRuns) {
            this.question = question;
            this.sampleRuns = sampleRuns;
        }

        public String getQuestion() {
            return question;
        }

        public List<String> getSampleRuns() {
            return sampleRuns;
        }
    }
}
