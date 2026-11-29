package com.example.coded.controller;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipEntry;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.AmazonS3;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.SdkClientException;
import com.amazonaws.services.s3.model.*;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.LabAssignment;
import com.example.coded.model.LabPart;
import com.example.coded.model.UploadedLabPart;
import com.example.coded.repository.CourseRepository;
import com.example.coded.repository.LabAssignmentRepository;
import com.example.coded.repository.UploadedLabPartRepository;
import com.example.coded.repository.UploadedLabRepository;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import com.amazonaws.services.s3.AmazonS3;
import com.example.coded.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;
import java.io.File;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipInputStream;

import org.springframework.beans.factory.annotation.Value;
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class S3Controller {

    @Autowired
    private S3Service s3Service;

    @Autowired
    private AmazonS3 amazonS3;
    private final LabAssignmentRepository labAssignmentRepository;
    private final UploadedLabPartRepository uploadedLabPartRepository;

    @Value("${coded.s3.bucket}")
    private String bucketName;

    public S3Controller(LabAssignmentRepository labAssignmentRepository, UploadedLabPartRepository uploadedLabPartRepository) {
        this.labAssignmentRepository = labAssignmentRepository;
        this.uploadedLabPartRepository = uploadedLabPartRepository;
    }

    @PostMapping("/upload")
    public void uploadFile(String bucketName, String key, MultipartFile file) throws IOException {

        System.out.println("Bucket Name: " + bucketName);
        System.out.println("Key: " + key);
        System.out.println("File Name: " + file.getOriginalFilename());
        System.out.println("File Size: " + file.getSize());

        // Create a temporary file
        File tempFile = File.createTempFile("upload-", file.getOriginalFilename());
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(file.getBytes());
        }

        // Create a PutObjectRequest to upload
        PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, key, tempFile);

        // Upload the file
        amazonS3.putObject(putObjectRequest);

        // Delete the temporary file
        tempFile.delete();
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteFile(@RequestParam String key) {
        try {
            System.out.println("Attempting to delete file from bucket: " + bucketName);
            System.out.println("Using key: " + key);

            amazonS3.deleteObject(bucketName, key);
            System.out.println("File deleted successfully");

            return ResponseEntity.ok("File deleted successfully");

        } catch (AmazonServiceException e) {
            System.err.println("Amazon service error: " + e);
            System.err.println("Status Code: " + e.getStatusCode());
            System.err.println("AWS Error Code: " + e.getErrorCode());
            System.err.println("Error Type: " + e.getErrorType());
            System.err.println("Request ID: " + e.getRequestId());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to delete file due to Amazon service error: " + e.getMessage());
        } catch (SdkClientException e) {
            System.err.println("Amazon SDK error: " + e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to delete file due to Amazon SDK error: " + e.getMessage());
        }
    }

    @PostMapping("/retrieve")
    public ResponseEntity<Void> retrieveFile(@RequestParam String key, @RequestParam Long labAssignmentId) {
        System.out.println("retrieve key: " + key);
        try {
            // Retrieve the file content from S3
            byte[] content = getFileFromS3(key);
            System.out.println(" try retrieve");


            // Parse the PDF content using the service
            s3Service.parsePDF(content, labAssignmentId);

            return ResponseEntity.ok().build();
        } catch (IOException | SdkClientException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
   @GetMapping("/downloadtolocal")
    public ResponseEntity<Resource> downloadFileToLocal(@RequestParam String key) {
        try {

            byte[] data = getFromS3(key);
            ByteArrayResource resource = new ByteArrayResource(data);

           return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=\"your-filename.ext\"") // Change the filename as needed
                    .contentLength(data.length)
                    .body(resource);
        } catch (Exception e) {
            e.printStackTrace(); // This will help you debug by printing stack traces
            return ResponseEntity.internalServerError().build();
        }
    }

    public byte[] getFromS3(String key) throws IOException {
        try {
            S3Object s3Object = amazonS3.getObject(new GetObjectRequest(bucketName, key));
            byte[] content = s3Object.getObjectContent().readAllBytes();
            System.out.println("Successfully retrieved file with key: " + key);
            return content;
        } catch (AmazonS3Exception e) {
            System.err.println("Error retrieving file with key: " + key);
            e.printStackTrace();
            throw e;
        }
    }

    private byte[] getFileFromS3(@RequestParam String key) throws IOException {
        S3Object s3Object = amazonS3.getObject(new GetObjectRequest(bucketName, key));
        return s3Object.getObjectContent().readAllBytes();
    }

    @GetMapping("/processZip")
    public ResponseEntity<String> processZipFile(@RequestParam String key, @RequestParam Long labId, @RequestParam Long stuId) {
        try {
            System.out.println("Entered process zip file method");
            byte[] zipData = getFromS3(key);
            Path tempZipPath = Files.createTempFile("zipProcessing", ".zip");
            Files.write(tempZipPath, zipData);

            handleZipFiles(tempZipPath, labId, stuId);//unzip and process
            Files.delete(tempZipPath);// delete the temp

            return ResponseEntity.ok("Zip file processed successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    public void handleZipFiles(Path zipPath, Long labId, Long stuId) throws IOException {

        LabAssignment labAssignment = labAssignmentRepository.findById(labId)
                .orElseThrow(() -> new IllegalArgumentException("LabAssignment not found"));

        List<LabPart> labParts = labAssignment.getLabParts();

        // Using Java's built-in ZipFile
        java.util.zip.ZipFile javaZipFile = new java.util.zip.ZipFile(zipPath.toFile());
        System.out.println("Opened with java.util.zip.ZipFile: " + javaZipFile.getName());

        // Using Apache Commons Compress ZipFile
        ZipFile apacheZipFile = new ZipFile(zipPath.toFile());
        System.out.println("Opened with org.apache.commons.compress.archivers.zip.ZipFile: " + apacheZipFile.toString());

        // Example of reading entries with Apache Commons ZipFile
        System.out.println("Entries from Apache Commons ZipFile:");
        Enumeration<ZipArchiveEntry> entries = apacheZipFile.getEntries();


        String zipName = "";

        while (entries.hasMoreElements()) {
            org.apache.commons.compress.archivers.zip.ZipArchiveEntry entry = entries.nextElement();
            System.out.println("Entry: " + entry.getName());

            String fileName = entry.getName();

            if (!fileName.endsWith(".py")) {
                zipName = fileName;
                continue;
            }

            for (LabPart labPart : labParts) {

                String labPartFileName = zipName + "Q" + labPart.getPartNo() + ".py";
                System.out.println( "FILENAME: " + fileName);

                if (entry.getName().equals(labPartFileName)) {
                    // Upload the file to S3
                    String fileKey = "user-uploads/" + stuId + "/" + fileName;
                    uploadInputStream( bucketName, fileKey, apacheZipFile.getInputStream( entry));

                    // Create an uploadedLabPart object
                    UploadedLabPart uploadedLabPart = new UploadedLabPart();
                    uploadedLabPart.setLabPart(labPart);
                    uploadedLabPart.setFileKey(fileKey);
                    uploadedLabPart.setAddedBy("Student Submission");
                    uploadedLabPart.setSourceCodeName("q" + labPart.getPartNo() + ".py");

                    // Save the uploadedLabPart object to the database
                    uploadedLabPartRepository.save(uploadedLabPart);

                    // Break out of the loop once a match is found
                    break;
                }
            }
        }

        // Close the files
        javaZipFile.close();
        apacheZipFile.close();
    }

    public void uploadInputStream(String bucketName, String key, InputStream inputStream) {
        // Create a PutObjectRequest to upload
        PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, key, inputStream, new ObjectMetadata());

        // Upload the file
        amazonS3.putObject(putObjectRequest);
    }


    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/getfilefromcloud")
    public ResponseEntity<Resource> getFileFromCloud(@RequestParam String key) {
        System.out.println("Inside getFileFromCloud method");
        System.out.println("The value of key inside getfilefromcloud is " + key);
        S3Object s3Object = amazonS3.getObject(new GetObjectRequest(bucketName, key));
        InputStreamResource resource = new InputStreamResource(s3Object.getObjectContent());

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM) // or determine the type based on file content or extension
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + key + "\"")
                .body(resource);
    }
    private void drainStream(InputStream inputStream) {
        byte[] buffer = new byte[1024]; // Buffer to consume the stream
        try {
            while (inputStream.read(buffer) >= 0) {} // Read till end
        } catch (IOException e) {
            System.err.println("Error draining the stream: " + e.getMessage());
        }
    }

    @GetMapping("/listZipContents")
    public List<Map<String, String>> listZipContents(Path zipPath, Long labId) throws IOException {
        List<Map<String, String>> codeFiles = new ArrayList<>();

        LabAssignment labAssignment = labAssignmentRepository.findById(labId)
                .orElseThrow(() -> new IllegalArgumentException("LabAssignment not found"));
        List<LabPart> labParts = labAssignment.getLabParts();

        try (ZipFile zipFile = new ZipFile(zipPath.toFile())) {
            Enumeration<ZipArchiveEntry> entries = zipFile.getEntries();

            while (entries.hasMoreElements()) {
                ZipArchiveEntry entry = entries.nextElement();
                if (entry.getName().endsWith(".py")) {
                    for (LabPart labPart : labParts) {
                        String expectedFileName = "Q" + labPart.getPartNo() + ".py";

                        if (entry.getName().endsWith(expectedFileName)) {
                            try (InputStream is = zipFile.getInputStream(entry)) {
                                String content = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                                Map<String, String> fileDetails = new HashMap<>();
                                fileDetails.put("filename", entry.getName());
                                fileDetails.put("filepath", entry.getName()); // or adjust as needed
                                fileDetails.put("content", content);

                                codeFiles.add(fileDetails);
                                break; // Assuming only one file per lab part is expected
                            }
                        }
                    }
                }
            }
        }
        return codeFiles;
    }



}
