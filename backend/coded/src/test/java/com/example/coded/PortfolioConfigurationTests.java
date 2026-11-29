package com.example.coded;

import com.example.coded.controller.CodeAnalysisController;
import com.example.coded.moss.MossController;
import com.example.coded.service.CodeAnalysisService;
import com.example.coded.service.OpenAIService;
import com.example.coded.service.S3Service;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PortfolioConfigurationTests {
    private CodeAnalysisController analysisController() {
        WebClient client = WebClient.builder().exchangeFunction(request -> {
            fail("An unconfigured integration must not make a network request");
            return null;
        }).build();
        return new CodeAnalysisController(mock(CodeAnalysisService.class), client);
    }

    @Test
    void sonarEndpointReportsUnavailableWithoutCredentials() {
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE,
                analysisController().getCodeAnalysisResults("example.py").block().getStatusCode());
    }

    @Test
    void sonarFetchDoesNotContactProviderWithoutConfiguration() {
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> analysisController().fetchIssues("example.py").block());
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, error.getStatusCode());
    }

    @Test
    void githubUploadDoesNotContactProviderWithoutConfiguration() {
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> analysisController().githubCodeUpload("example", "example.py", "lab", "src"));
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, error.getStatusCode());
    }

    @Test
    void aiGenerationRejectsUnconfiguredCallBeforeReadingStudentData() {
        S3Service storage = mock(S3Service.class);
        ResponseStatusException error = assertThrows(ResponseStatusException.class,
                () -> new OpenAIService(storage).generateFileUploadKey(null));
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, error.getStatusCode());
        verifyNoInteractions(storage);
    }

    @Test
    void mossEndpointsReportUnavailableBeforeOpeningConnectionOrReadingUploads() {
        MossController controller = new MossController();
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, controller.submitToMoss().getStatusCode());
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE,
                controller.uploadAndSubmitToMoss(null, "java").getStatusCode());
    }
}
