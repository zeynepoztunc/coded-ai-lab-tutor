package com.example.coded.moss;

import org.springframework.beans.factory.annotation.Value;
//import it.zielke.moji.SocketClient;

import java.io.File;
import java.net.URL;
import java.util.Collection;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RestController
@RequestMapping("/moss")
public class MossController {

    @Value("${coded.moss.user-id}")
    private String mossUserId;

    @Value("${coded.moss.examples-directory}")
    private String examplesDirectory;

    @Autowired
    private SocketClient socketClient;

    @GetMapping("/submit")
    public ResponseEntity<String> submitToMoss() {
        if (!org.springframework.util.StringUtils.hasText(mossUserId)) {
            return ResponseEntity.status(503).body("Similarity analysis is not configured. Set MOSS_USER_ID.");
        }
        try {
            Collection<File> files = FileUtils.listFiles(new File(
                    examplesDirectory), new String[] { "java" }, true);

            socketClient.setUserID(mossUserId);
            socketClient.setLanguage("java");

            socketClient.run();

            for (File f : files) {
                socketClient.uploadFile(f);
            }

            socketClient.sendQuery();

            URL results = socketClient.getResultURL();
            return ResponseEntity.ok("Results available at " + results.toString());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    /*@PostMapping("/upload-and-submit")
    public ResponseEntity<String> uploadAndSubmitToMoss(@RequestParam("files") MultipartFile[] files) {
        try {
            String basePath = System.getProperty("java.io.tmpdir") + "/MOSSUploads/";
            createDirectory(basePath); // Ensure the base path exists

            for (MultipartFile file : files) {
                String relativePath = file.getOriginalFilename();
                File destinationFile = new File(basePath + relativePath);
                createDirectory(destinationFile.getParent());
                file.transferTo(destinationFile);
            }

            String result = processWithMoss(basePath);
            deleteDirectory(new File(basePath));

            return ResponseEntity.ok( result);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
*/
    @PostMapping("/upload-and-submit")
    public ResponseEntity<String> uploadAndSubmitToMoss(
            @RequestParam("files") MultipartFile[] files,
            @RequestParam(value = "language", defaultValue = "java") String language) {
        if (!org.springframework.util.StringUtils.hasText(mossUserId)) {
            return ResponseEntity.status(503).body("Similarity analysis is not configured. Set MOSS_USER_ID.");
        }
        try {
            String basePath = System.getProperty("java.io.tmpdir") + "/MOSSUploads/";
            createDirectory(basePath); // Ensure the base path exists

            for (MultipartFile file : files) {
                String relativePath = file.getOriginalFilename();
                File destinationFile = new File(basePath + relativePath);
                createDirectory(destinationFile.getParent());
                file.transferTo(destinationFile);
            }

            String result = processWithMoss(basePath, language);
            deleteDirectory(new File(basePath));

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    private void createDirectory(String path) {
        File directory = new File(path);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    private void deleteDirectory(File directory) {
        File[] allContents = directory.listFiles();
        if (allContents != null) {
            for (File file : allContents) {
                deleteDirectory(file);
            }
        }
        directory.delete();
    }

/*    private String processWithMoss(String directoryPath) throws Exception {
        Collection<File> files = FileUtils.listFiles(new File(directoryPath), new String[] { "java" }, true);
        socketClient.setUserID(mossUserId);
        socketClient.setLanguage("java");

        socketClient.run();

        for (File file : files) {
            socketClient.uploadFile(file);
        }

        socketClient.sendQuery();
        URL results = socketClient.getResultURL();
        socketClient.close(); // Ensure to close the connection after processing

        return results.toString();
    }*/



    private String processWithMoss(String directoryPath, String language) throws Exception {
        // Close any previous connections if necessary
        if (socketClient.getCurrentStage() != Stage.DISCONNECTED) {
            socketClient.safeClose();
        }

        // Set up the connection and language settings
        socketClient.setUserID(mossUserId);
        socketClient.setLanguage(language);

        // Establish connection and prepare for file uploads
        try {
            socketClient.run();
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize connection: " + e.getMessage());
        }

        // Upload files
        Collection<File> files = FileUtils.listFiles(new File(directoryPath), getFileExtensions(language), true);
        for (File file : files) {
            try {
                socketClient.uploadFile(file);
            } catch (Exception e) {
                throw new RuntimeException("Failed to upload file: " + file.getName() + ", error: " + e.getMessage());
            }
        }

        // Send query to MOSS
        try {
            socketClient.sendQuery();
        } catch (Exception e) {
            throw new RuntimeException("Failed to send query to MOSS: " + e.getMessage());
        }

        // Retrieve results
        URL results = null;
        try {
            results = socketClient.getResultURL();
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve results URL: " + e.getMessage());
        }
        // Close the client connection
        socketClient.safeClose();

        // Check results URL
        if (results == null) {
            throw new RuntimeException("No results URL received from MOSS.");
        }

        return results.toString();
    }







    private String[] getFileExtensions(String language) {
        switch (language.toLowerCase()) {
            case "java":
                return new String[]{"java"};
            case "python":
                return new String[]{"py"};
            case "c":
                return new String[]{"c", "h"};
            case "cpp":
            case "c++":
                return new String[]{"cpp", "hpp", "cxx", "hxx"};
            case "javascript":
                return new String[]{"js"};
            // Add more cases as necessary for other languages
            default:
                throw new IllegalArgumentException("Unsupported language: " + language);
        }
    }








}
