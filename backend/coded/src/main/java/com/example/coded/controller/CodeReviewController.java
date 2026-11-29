package com.example.coded.controller;

import com.example.coded.dto.CodeReviewDTO;
import com.example.coded.dto.UploadedLabDTO;
import com.example.coded.exception.NotFoundException;
import com.example.coded.model.CodeReview;
import com.example.coded.model.UploadedLab;
import com.example.coded.model.UploadedLabPart;
import com.example.coded.service.CodeAnalysisService;
import com.example.coded.service.CodeReviewService;
import org.kohsuke.github.GHCreateRepositoryBuilder;
import org.kohsuke.github.GHOrganization;
import org.kohsuke.github.GitHub;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.IOException;
import java.util.List;


@Controller
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("codefeedback")
@RestController
public class CodeReviewController {
    private CodeReviewService codeReviewService;
    public CodeReviewController(CodeReviewService codeReviewService) {
        this.codeReviewService = codeReviewService;
    }

    @PostMapping("/addcodefeedback")
    public ResponseEntity<?> addCodeFeedback(@RequestParam("comment") String comment, @RequestParam("lineofcode") long lineOfCode, @RequestParam("whocommented") long whoCommented,  @RequestParam("commentedOn") long commentedOn,  @RequestParam("codefilekey") String codeFileKey,  @RequestParam("labid") Long labID) throws IOException {


        //burada da belki direkt codereview olarak input aliriz
        System.out.println("Inside addCodeFeedback");
        System.out.println("Comment" + comment);
        System.out.println("lineofcode" + lineOfCode);
        System.out.println("whocommented" + whoCommented);
        System.out.println("commentedOn" + commentedOn);
        System.out.println("codeFileKey" + codeFileKey);        System.out.println("getUploadedLabById" + labID);

        CodeReview codeReview = new CodeReview();
        codeReview.setCodeFileKey(codeFileKey);
        codeReview.setLineOfCode(lineOfCode);
        codeReview.setComment(comment);
        codeReview.setAddedBy(whoCommented+"");
        codeReview.setUploadedLabs(codeReviewService.getUploadedLabById(labID, commentedOn));


        codeReview.setWhoCommented(codeReviewService.getUser(whoCommented));
        codeReview.setCommentedOn(codeReviewService.getUser(commentedOn));
        CodeReview newCodeReview = codeReviewService.addCodeReview(codeReview);
        if (newCodeReview != null && newCodeReview.getId() != null) {
            return ResponseEntity.ok(newCodeReview.getId());
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create code feedback");
        }    }

    @PutMapping("/updatecodefeedback")
    public ResponseEntity<CodeReview> updateCodeFeedback(@RequestBody CodeReview codeReview) throws IOException {

        System.out.println("Inside addCodeFeedback");
        System.out.println("Comment" + codeReview.getComment());
        System.out.println("lineofcode" + codeReview.getLineOfCode());
        System.out.println("whocommented" + codeReview.getWhoCommented());
        System.out.println("commentedOn" + codeReview.getCommentedOn());
        System.out.println("codeFileKey" + codeReview.getCodeFileKey());
        System.out.println("id" + codeReview.getId());


        try {
            CodeReview newCodeReview = codeReviewService.updateCodeReview(codeReview);
            return new ResponseEntity<>(newCodeReview, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/getcodefeedback")
    public ResponseEntity<List<CodeReviewDTO>> getCodeFeedback(@RequestParam("commentedon") Long commentedOn, @RequestParam("whocommented") Long whoCommented, @RequestParam("codefilekey") String codeFileKey) throws IOException {
        System.out.println("commentedon"+commentedOn);
        System.out.println("whoCommented"+whoCommented);

        try {
            List<CodeReviewDTO> newCodeReview = codeReviewService.getCodeReviewsForStudent(commentedOn, whoCommented, codeFileKey);
            System.out.println(newCodeReview);
            return new ResponseEntity<>(newCodeReview, HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    @DeleteMapping("/deletecodefeedback")
    public ResponseEntity<?> gdeleteCodeFeedback(@RequestParam("lineofcode") Long lineOfCode, @RequestParam("commentedon") Long commentedOn, @RequestParam("whoCommented") Long whoCommented, @RequestParam("codefilekey") String codeFileKey) throws IOException {
        try {
            System.out.println("The whocommented" + whoCommented);
            System.out.println("The commentedon" + commentedOn);

            codeReviewService.deleteCodeReviewByInfo( lineOfCode, commentedOn, whoCommented, codeFileKey);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (NotFoundException ex) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }




}
