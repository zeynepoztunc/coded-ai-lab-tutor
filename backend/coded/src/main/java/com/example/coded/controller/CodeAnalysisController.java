package com.example.coded.controller;

import org.springframework.beans.factory.annotation.Value;
import com.example.coded.dto.CodeAnalysisDTO;
import com.example.coded.dto.UploadedLabDTO;
import com.example.coded.model.*;
import com.example.coded.payload.response.JwtResponse;
import com.example.coded.repository.CourseRepository;
import com.example.coded.security.jwt.JwtUtils;
import com.example.coded.service.CodeAnalysisService;
import com.example.coded.service.UploadedLabService;
import com.example.coded.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.apache.bcel.classfile.Code;
import org.kohsuke.github.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.client.RestTemplate;

import java.awt.desktop.SystemSleepEvent;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import org.springframework.util.MultiValueMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Controller
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("codeanalysis")
@RestController
public class CodeAnalysisController {

    //private final Fileservice fileService;
    //private final UserService userService;
    //private final RestTemplate restTemplate;
    private JwtUtils jwtUtils;
    private final CodeAnalysisService codeAnalysisService;
    @Value("${coded.github.token}")
    private String GITHUB_TOKEN;
    @Value("${coded.github.organization}")
    private String GITHUB_ORG_NAME;

    @Value("${coded.sonar.token}")
    private String SONARCLOUD_TOKEN;
    @Value("${coded.sonar.organization}")
    private String SONARCLOUD_ORGANIZATIONAL_KEY;
    @Value("${coded.sonar.component}")
    private String SONARCLOUD_COMPONENT;

    private final WebClient webClient;

    private final String SONARCLOUD_API_URL = "https://sonarcloud.io/api/issues/search";


    private String REPO_NAME = "";
    public CodeAnalysisController(CodeAnalysisService codeAnalysisService, WebClient webClient) {
        this.codeAnalysisService = codeAnalysisService;
        this.webClient = webClient;
    }

    /**
     * This method creates a new repo inside the organization for a new lab
     * @return if repo is created or not
     */
    public ResponseEntity<String> createRepo(String repo_name) throws IOException {
        requireGitHubConfiguration();
        GitHub github = GitHub.connectUsingOAuth(GITHUB_TOKEN);
        GHOrganization org = github.getOrganization(GITHUB_ORG_NAME);
        //The incoming repo name should be the folder path right?
        GHCreateRepositoryBuilder builder = org.createRepository(repo_name);
         builder.description("")
                .private_(true)  // Student submissions stay private.
                .create();

        System.out.println("The repo is created");

        return ResponseEntity.ok("New repo created successfully: " + repo_name);
    }

    private void requireGitHubConfiguration() {
        if (!StringUtils.hasText(GITHUB_TOKEN) || !StringUtils.hasText(GITHUB_ORG_NAME)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Code upload is not configured. Set CODED_GITHUB_TOKEN and CODED_GITHUB_ORGANIZATION.");
        }
    }

    private String extractJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }


    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile( MultipartFile file, @RequestParam("reponame") String repoName, @RequestParam("directorypath") String directoryPath, @RequestParam("uploadedlabid") Long uploadedLabId, @RequestParam("studentid") Long studentId){
        System.out.println("Inside the uploadfile method");
        //create the code analysis instance here and add it to database

        //String token = extractJwtFromRequest(request);
        System.out.println("After extracting jwt");


        try {
            //studentId = jwtUtils.getUserIdFromJwtToken(token);
            System.out.println("The student token is" );

        } catch (Exception e) {
            // Log the exception and handle the error appropriately
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("No file uploaded");
        }
        try {
            byte[] bytes = file.getBytes();
            // Assuming the file should be uploaded immediately after saving
            System.out.println("The student file is taken" + bytes);

            //Uploading code to Github
            githubCodeUpload(new String(bytes), file.getOriginalFilename(), repoName, directoryPath);
            CodeAnalysis codeAnalysis = new CodeAnalysis();
            codeAnalysis.setS3FileKey(file.getOriginalFilename());
            codeAnalysis.setUploadDate(LocalDateTime.now());
            //burayi duzeltmek icin selcene zeynepe sor
            //codeAnalysis.setUploadedLabs(codeAnalysisService.getUploadedLab(uploadedLabId, studentId));
            //codeAnalysisService.addCodeAnalysis(codeAnalysis);
            //printIssues();
            return ResponseEntity.ok("File uploaded and committed to GitHub successfully: " + file.getOriginalFilename() + "Added to repo successfully");

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to upload file due to: " + e.getMessage());
        }
    }
    @PostMapping("/uploadMultipleFiles")
    public ResponseEntity<String> uploadMultipleFiles(MultipartFile[] files, @RequestParam("reponame") String repoName, @RequestParam("directorypath") String directoryPath, @RequestParam("uploadedlabid") Long uploadedLabId, @RequestParam("studentid") Long studentId) {
        System.out.println("Inside the uploadfile method");

        // Check if the array contains any files
        if (files == null || files.length == 0) {
            return ResponseEntity.badRequest().body("No files uploaded");
        }

        List<String> filenames = new ArrayList<>();

        for (MultipartFile file : files) {
            if (file.isEmpty()) {
                continue; // Skip empty files or handle accordingly
            }
            try {
                byte[] bytes = file.getBytes();
                System.out.println("The student file is taken" + bytes);
                Long value = 1L;
                // Uploading code to Github
                githubCodeUpload(new String(bytes), file.getOriginalFilename(), repoName, directoryPath);
                CodeAnalysis codeAnalysis = new CodeAnalysis();
                codeAnalysis.setS3FileKey(file.getOriginalFilename());
                codeAnalysis.setUploadDate(LocalDateTime.now());
                codeAnalysis.setAnalyzed(false);
                codeAnalysis.setAddedBy("Selin");
                codeAnalysis.setUploadedLabs(codeAnalysisService.getUploadedLab(uploadedLabId, studentId));
                //codeAnalysis.setStudent(codeAnalysisService.getStudent(studentId));
                codeAnalysis.setCodeAnalysisId(value);
                codeAnalysisService.addCodeAnalysis(codeAnalysis);
                // database'e ekle

                filenames.add(file.getOriginalFilename());
            } catch (IOException e) {
                e.printStackTrace();
                return ResponseEntity.status(500).body("Failed to upload file due to: " + e.getMessage());
            }
        }

        if (filenames.isEmpty()) {
            return ResponseEntity.badRequest().body("No files uploaded successfully");
        }

        return ResponseEntity.ok("Files uploaded and committed to GitHub successfully: " + String.join(", ", filenames));
    }


    @GetMapping("/getallfiles")
    public ResponseEntity<List<CodeAnalysis>> getAllFiles(@RequestParam("userid") Long userId, @RequestParam("labid") Long labId){
        return (ResponseEntity<List<CodeAnalysis>>) codeAnalysisService.getCodeAnalysisForStudent(userId, labId);
    }




    public void printIssues(String fileKey) {
        fetchIssues(fileKey).subscribe(
                issues -> System.out.println(issues), // This is called when the Mono completes successfully
                error -> System.err.println("Error fetching issues: " + error.getMessage()) // This is called if there's an error
        );
    }

    /*
    @PostMapping("/savetorepo")
    public ResponseEntity<CodeAnalysis> saveToRepo( @RequestBody CodeAnalysisDTO codeAnalysisDTO) {
        CodeAnalysis codeAnalysis = convertToEntity(codeAnalysisDTO);

        //CodeAnalysis newCodeAnalysis = codeAnalysisService.addCodeAnalysisToUploadedLab(labAssignmentId, studentId, codeAnalysis);
        CodeAnalysis newCodeAnalysis = codeAnalysisService.addCodeAnalysis(codeAnalysis);

        // Return the newly created UploadedLabDTO
        return new ResponseEntity<CodeAnalysis>(newCodeAnalysis, HttpStatus.CREATED);
    }*/


    private CodeAnalysis convertToEntity(CodeAnalysisDTO codeAnalysisDTO) {
        CodeAnalysis codeAnalysis = new CodeAnalysis();

        //uploadedLab.setId(uploadedLabDto.getId());// do we need this
        codeAnalysis.setAnalysis_results(codeAnalysisDTO.getAnalysis_results());
        codeAnalysis.setUploadDate(codeAnalysisDTO.getUploadDate());
        codeAnalysis.setS3FileKey(codeAnalysisDTO.getS3FileKey());
        codeAnalysis.setAnalyzed(codeAnalysisDTO.isAnalyzed());
        return codeAnalysis;
    }


    /**
     * Upload student code to Github

    public void githubCodeUpload(String content, String filePath, String commitMessage, String repoName) throws IOException {
        GitHub github = GitHub.connectUsingOAuth(GITHUB_TOKEN);
        GHRepository repo = github.getRepository(GITHUB_ORG_NAME + "/" + repoName);
        repo.createContent()
                .content(content)
                .path(filePath)
                .message(commitMessage)
                .branch("main")
                .commit();
    }*/

    public void githubCodeUpload(String content, String filePath, String repoName, String directoryPath) throws IOException {
        requireGitHubConfiguration();
        GitHub github = GitHub.connectUsingOAuth(GITHUB_TOKEN);
        GHRepository repo = github.getRepository(GITHUB_ORG_NAME + "/" + repoName);
        String newFilePath = directoryPath + "/" + filePath;

        System.out.println("The repo: " + repo);
        System.out.println("The new file path: " + newFilePath);
        System.out.println("The directoryPath: " + directoryPath);
        System.out.println("The filePath: " + filePath);

        try {
            GHContent contentFile = repo.getFileContent(newFilePath);
            // If the file exists, update it
            contentFile.update(content, "Updating file at " + newFilePath);
            System.out.println("File updated.");
        } catch (FileNotFoundException e) {
            // If the file does not exist, create it
            System.out.println("File does not exist, creating it.");
            repo.createContent()
                    .content(content)
                    .path(newFilePath)
                    .message("Creating new file at " + newFilePath)
                    .branch("main")
                    .commit();
        }
    }


    @GetMapping("/getAnalysis")
    public Mono<ResponseEntity<String>> getCodeAnalysisResults(@RequestParam("filekey") String fileKey) {
        if (!StringUtils.hasText(SONARCLOUD_TOKEN)
                || !StringUtils.hasText(SONARCLOUD_COMPONENT)
                || !StringUtils.hasText(SONARCLOUD_ORGANIZATIONAL_KEY)) {
            return Mono.just(ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Sonar analysis is not configured. Set SONAR_TOKEN, SONAR_ORGANIZATION and SONAR_COMPONENT."));
        }

        System.out.println("entered here");
        System.out.println("The fileKey " + fileKey);
        String newComponent = SONARCLOUD_COMPONENT + "/" +fileKey;
        System.out.println("The fileKey " + fileKey);
        System.out.println("Before calling fetchIssues");
        fetchIssues(fileKey);
        System.out.println("After calling fetchIssues");
        System.out.println("Before calling printIssues");
        printIssues(fileKey);
        System.out.println("After calling printIssues");
        System.out.println("Before calling printIssues");
        printIssues(newComponent);
        System.out.println("After calling printIssues");

        // Use the studentId if needed, or ensure its necessity if it's not being used
        return fetchIssues(fileKey)
                .map(body -> ResponseEntity.ok().body(body))
                .onErrorResume(e -> Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build()));
    }


    public Mono<String> fetchIssues(String fileKey) {
        if (!StringUtils.hasText(SONARCLOUD_TOKEN)
                || !StringUtils.hasText(SONARCLOUD_COMPONENT)
                || !StringUtils.hasText(SONARCLOUD_ORGANIZATIONAL_KEY)) {
            return Mono.error(new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE, "Sonar analysis is not configured."));
        }
        //component key'e degistirecegiz
        //filekey aslinda sonarqube ismi konulmus path olmali
        //your_project:src/main/java/com/example/YourClass.java
        //githubdaki path'i sonarcloud componenta yapistiracagiz
        //SONARCLOUD_COMPONENT da bilkent repo icin degisecek
        System.out.println("The filekey" + fileKey);
        String newComponent = SONARCLOUD_COMPONENT + "/" + fileKey;
        System.out.println("The new component" + newComponent);
        return webClient.get()
                .uri(uriBuilder -> uriBuilder.path("/issues/search")
                        .queryParam("componentKeys", SONARCLOUD_COMPONENT)
                        .queryParam("organizations", SONARCLOUD_ORGANIZATIONAL_KEY)
                        .queryParam("ps", 200)
                        .build())
                .headers(headers -> headers.setBearerAuth(SONARCLOUD_TOKEN))
                .retrieve()
                .bodyToMono(String.class);
    }


    /*
    public String getIssuesWithLineInfo(String projectKey, String filePath) {
        String requestUrl = apiUrl + "?componentKeys=" + projectKey + ":" + filePath + "&additionalFields=_all";

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(userToken, ""); // SonarCloud token authentication
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(requestUrl, HttpMethod.GET, entity, String.class);
        return response.getBody();
    }

     */



}
