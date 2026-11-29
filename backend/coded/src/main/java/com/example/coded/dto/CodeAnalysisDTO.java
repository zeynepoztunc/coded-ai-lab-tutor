package com.example.coded.dto;

import com.example.coded.model.CodeAnalysis;
import com.example.coded.model.UploadedLab;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
public class CodeAnalysisDTO {

    private String s3FileKey;
    private String analysis_results;
    private LocalDateTime uploadDate;
    private boolean analyzed;
    private UploadedLab uploadedLab;


    public static CodeAnalysisDTO fromEntity(CodeAnalysis codeAnalysis) {
        CodeAnalysisDTO dto = new CodeAnalysisDTO();
        dto.setS3FileKey(codeAnalysis.getS3FileKey());
        dto.setAnalysis_results(codeAnalysis.getAnalysis_results());
        dto.setUploadDate(codeAnalysis.getUploadDate());
        dto.setAnalyzed(codeAnalysis.isAnalyzed());
        //dto.setUploadedLab(codeAnalysis.getUploadedLabs().getId());
        return dto;
    }

}
