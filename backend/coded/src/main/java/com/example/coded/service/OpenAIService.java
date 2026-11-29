package com.example.coded.service;

import org.springframework.beans.factory.annotation.Value;
import com.example.coded.service.S3Service;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;

import com.example.coded.model.LabPart;
import com.example.coded.model.TestCase;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class OpenAIService {

    private final S3Service s3Service;

    @Value("${coded.openai.api-key}")
    private String apiKey;

    @Value("${coded.s3.bucket}")
    private String bucketName;

    public OpenAIService(S3Service s3Service) {
        this.s3Service = s3Service;
    }

    public String generateFileUploadKey(TestCase testCase) throws JsonProcessingException {
        if (!org.springframework.util.StringUtils.hasText(apiKey)
                || !org.springframework.util.StringUtils.hasText(bucketName)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.SERVICE_UNAVAILABLE,
                    "AI test generation is not configured. Set OPENAI_API_KEY and S3_BUCKET.");
        }

        LabPart labPart = testCase.getLabPart();

        String exampleIO = labPart.getExampleIO();
        String question = labPart.getQuestion();

        String testCaseInput = testCase.getInput();
        String testCaseOutput = testCase.getOutput();
        String answerKey = testCase.getAnswerKey();

        String prompt = "We want to test different student codes to see if they run correctly. We have a lot of different student codes. We want to run the same test for each student code and check which ones work and which ones do not. The student's code, which must be tested in pytest, is in a file temp.py. Our goal is to observe whether the code in temp.py behaves as expected in the sample runs. " +
                "Now i will give you the question and sample runs for the question." + "\n" +
                "Given this question: " + question + "\n" +
                "these are the sample runs: " + exampleIO + "\n" +
                "The question will be solved in Python. " + "\n" +
                "Here is a correct solution to this problem. " + answerKey + "\n" +
                "Generate a single Pytest test function to test the answer key and these sample runs. " +
                "Assume the written code that will be tested is named as temp.py. " + "\n" +
                "Use @pytest.mark.parameterize to read data from and write data to the console. " +
                //"Generate a Pytest test code that will take the following input " + testCaseInput +
                //" and output " + testCaseOutput + "\n" +
                "Give code only. Do not write anything other than code. Do not include any markdown formatting syntax such as ``` or ```.";

        System.out.println(" PROMPT: " + prompt);


        String fileKey = "TestCases/test_" + testCase.getCreationDate() + ".py";

        //s3Service.uploadFileContent(bucketName, fileKey, response);


        RestTemplate restTemplate = new RestTemplate(); // Instantiate RestTemplate locally

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        String model = "gpt-3.5-turbo";
        int max_tokens = 3000;

        String systemPrompt = "You are a Pytest test generator. You will generate Pytest code to test the contents of a temp.py python code according to a given question, sample runs and/or input-output pairs.";

        // Define your request body as a Java object
        //OpenAIRequest requestBody = new OpenAIRequest( prompt, model, max_tokens);

        List<ChatMessage> messages = new ArrayList<>();
        messages.add(new ChatMessage("system", systemPrompt));
        messages.add(new ChatMessage("user", prompt));
        ChatRequest requestBody = new ChatRequest(model, messages);


        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(requestBody);

        HttpEntity<String> request = new HttpEntity<>(json, headers);

        ResponseEntity<String> responseEntity = restTemplate.postForEntity(
                "https://api.openai.com/v1/chat/completions",
                request,
                String.class);

        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            // Parse the JSON string
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode rootNode = objectMapper.readTree( responseEntity.getBody());

            System.out.println( rootNode);

            // Get the choices array
            JsonNode choicesNode = rootNode.get("choices");

            // Check if choicesNode is not null and has elements
            if (choicesNode != null && choicesNode.isArray() && choicesNode.size() > 0) {
                // Get the first choice
                JsonNode choice = choicesNode.get(0);

                // Get the message object from the choice
                JsonNode messageNode = choice.get("message");

                // Get the content of the message
                String answerMessage = messageNode.get("content").asText();

                System.out.println(" Answer: " + answerMessage);

                s3Service.uploadFileContent(bucketName, fileKey, answerMessage);
            }

            // Get the 'choices' array
            //JsonNode choicesNode = rootNode.get("choices");

            // Assuming there is only one choice in the array, get its 'text' field
            //String generatedCode = choicesNode.get(0).get("text").asText();

            // Print the generated code
            //System.out.println("Generated code: " + generatedCode);

            //s3Service.uploadFileContent(bucketName, fileKey, generatedCode);

            //System.out.println(responseEntity.getBody());
            //return responseEntity.getBody();
        } else {
            // Handle error
            //return null;
            System.out.println( "Error openai");
        }

        return fileKey;
    }
}

class OpenAIRequest {
    private String prompt;
    private String model;
    private int max_tokens;

    public OpenAIRequest(String prompt, String model, int max_tokens) {
        this.prompt = prompt;
        this.model = model;
        this.max_tokens = max_tokens;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getMax_tokens() { return max_tokens; }

    public void setMax_tokens(int max_tokens) { this.max_tokens = max_tokens; }
}

class ChatMessage {
    private String role;
    private String content;

    public ChatMessage(String role, String content) {
        this.role = role;
        this.content = content;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

class ChatRequest {
    private String model;
    private List<ChatMessage> messages;

    public ChatRequest(String model, List<ChatMessage> messages) {
        this.model = model;
        this.messages = messages;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public List<ChatMessage> getMessages() {
        return messages;
    }

    public void setMessages(List<ChatMessage> messages) {
        this.messages = messages;
    }
}
